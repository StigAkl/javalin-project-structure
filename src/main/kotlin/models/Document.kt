package result.models

data class Document(val id: Int, val title: String, val content: String)

data class CreateDocumentRequest(val id: Int, val title: String, val content: String)

data class UpdateDocumentRequest(val id: Int, val title: String?, val content: String?)
