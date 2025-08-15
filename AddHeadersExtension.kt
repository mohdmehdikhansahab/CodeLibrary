import burp.api.montoya.BurpExtension
import burp.api.montoya.MontoyaApi
import burp.api.montoya.http.handler.HttpHandler
import burp.api.montoya.http.handler.HttpRequestToBeSent
import burp.api.montoya.http.handler.HttpResponseReceived
import burp.api.montoya.http.handler.RequestToBeSentAction
import burp.api.montoya.http.handler.ResponseReceivedAction
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class AddHeadersExtension : BurpExtension, HttpHandler {

    override fun initialize(api: MontoyaApi) {
        api.extension().setName("Add Custom Headers (Kotlin)")
        api.http().registerHttpHandler(this)
        api.logging().logToOutput("✅ AddHeadersExtension loaded successfully.")
    }

    override fun handleHttpRequestToBeSent(requestToBeSent: HttpRequestToBeSent): RequestToBeSentAction {
        val formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")
        val timestamp = LocalDateTime.now().format(formatter)

        val updatedRequest = requestToBeSent
            .withAddedHeader("X-Bug-Bounty", "HackerOne-<Your-Username>")
            .withAddedHeader("X-Bug-Bounty", "Timestamp-$timestamp")
        return RequestToBeSentAction.continueWith(updatedRequest)
    }

    override fun handleHttpResponseReceived(responseReceived: HttpResponseReceived): ResponseReceivedAction {
        // No modification; continue with original response
        return ResponseReceivedAction.continueWith(responseReceived)
    }
}
