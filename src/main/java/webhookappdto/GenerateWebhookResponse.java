package webhookappdto;



import com.fasterxml.jackson.annotation.JsonAlias;

public class GenerateWebhookResponse {
    // some APIs use "webhook", "webhookUrl", "webhook_url"; we allow aliasing
    @JsonAlias({"webhook", "webhookUrl", "webhook_url"})
    private String webhook;

    @JsonAlias({"accessToken", "access_token", "access"})
    private String accessToken;

    public GenerateWebhookResponse() {}

    public String getWebhook() { return webhook; }
    public void setWebhook(String webhook) { this.webhook = webhook; }
    public String getAccessToken() { return accessToken; }
    public void setAccessToken(String accessToken) { this.accessToken = accessToken; }
}

