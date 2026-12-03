package com.itera.pam.p10.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.itera.pam.p10.AiRepository
import com.itera.pam.p10.MockAiRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Hands-on 3: AI-Powered Chat UI (Bukti Utama Hands-on 1-3)
// Menggabungkan UI chat (LazyColumn + bubble pesan + loading), prompt engineering (buildPrompt),
// dan AiRepository (MockAiRepository / RealAiRepository) melalui ChatViewModel.

data class ChatMessage(
    val isUser: Boolean,
    val text: String,
    val isError: Boolean = false
)

data class ChatUiState(
    val messages: List<ChatMessage> = emptyList(),
    val input: String = "",
    val isLoading: Boolean = false
)

class ChatViewModel(
    private val repository: AiRepository = MockAiRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    fun ubahInput(nilaiBaru: String) {
        _uiState.update { it.copy(input = nilaiBaru) }
    }

    fun kirimPesan() {
        val current = _uiState.value
        val pertanyaan = current.input.trim()
        if (current.isLoading || pertanyaan.isBlank()) return

        _uiState.update {
            it.copy(
                messages = it.messages + ChatMessage(isUser = true, text = pertanyaan),
                input = "",
                isLoading = true
            )
        }

        viewModelScope.launch {
            val promptLengkap = buildPrompt(pertanyaan)
            val balasan = repository.ask(promptLengkap).fold(
                onSuccess = { ChatMessage(isUser = false, text = it) },
                onFailure = {
                    ChatMessage(
                        isUser = false,
                        text = "Gagal memproses: ${it.message ?: "kesalahan tidak diketahui"}",
                        isError = true
                    )
                }
            )
            _uiState.update {
                it.copy(
                    messages = it.messages + balasan,
                    isLoading = false
                )
            }
        }
    }
}

@Composable
fun Handson3Screen() {
    var gunakanRealApi by remember { mutableStateOf(false) }
    val viewModel = remember(gunakanRealApi) {
        val repo: AiRepository = if (gunakanRealApi) RealAiRepository() else MockAiRepository()
        ChatViewModel(repo)
    }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()

    LaunchedEffect(uiState.messages.size) {
        if (uiState.messages.isNotEmpty()) {
            listState.animateScrollToItem(uiState.messages.lastIndex)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Hands-on 3: AI-Powered Chat UI", style = MaterialTheme.typography.titleMedium)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = !gunakanRealApi,
                onClick = { gunakanRealApi = false },
                label = { Text("MockAiRepository") }
            )
            FilterChip(
                selected = gunakanRealApi,
                onClick = { gunakanRealApi = true },
                label = { Text("RealAiRepository (Gemini)") }
            )
        }

        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (uiState.messages.isEmpty()) {
                item {
                    Text(
                        "Ketik pertanyaan di bawah untuk memulai chat dengan AI.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            items(uiState.messages) { pesan ->
                ChatBubble(pesan)
            }
        }

        if (uiState.isLoading) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                Text("AI sedang menyusun jawaban...", style = MaterialTheme.typography.bodySmall)
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = uiState.input,
                onValueChange = viewModel::ubahInput,
                label = { Text("Tulis pesan...") },
                modifier = Modifier.weight(1f),
                enabled = !uiState.isLoading
            )
            Button(
                onClick = viewModel::kirimPesan,
                enabled = !uiState.isLoading && uiState.input.isNotBlank()
            ) {
                Text("Kirim")
            }
        }
    }
}

@Composable
private fun ChatBubble(message: ChatMessage) {
    val alignment = if (message.isUser) Alignment.CenterEnd else Alignment.CenterStart
    val containerColor = when {
        message.isUser -> MaterialTheme.colorScheme.primaryContainer
        message.isError -> MaterialTheme.colorScheme.errorContainer
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val contentColor = when {
        message.isUser -> MaterialTheme.colorScheme.onPrimaryContainer
        message.isError -> MaterialTheme.colorScheme.onErrorContainer
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = alignment
    ) {
        Surface(
            color = containerColor,
            contentColor = contentColor,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.widthIn(max = 300.dp)
        ) {
            Text(
                text = message.text,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
