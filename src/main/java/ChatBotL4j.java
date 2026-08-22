
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

void main() {
  ChatModel chatModel = OpenAiChatModel.builder()
      .baseUrl("foo")
      .apiKey("foo")
      .modelName("foo")
      .build();
}
