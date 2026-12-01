package Module_2_Design_Patterns.Class_5_Factory.SimpleFactory.MoreThanOneType.Embedding;

public class OpenAIEmbeddingClient implements AIVectorEmbeddingClient{
    @Override
    public void embed(String prompt) {
        System.out.println("Embedding from OpenAI");
    }
}
