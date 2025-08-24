package result.repository

import result.models.Document

interface DocumentRepository {
  fun getDocumentById(id: Int): Document?
  fun createDocument(title: String, content: String): Document
  fun updateDocument(id: Int, title: String?, content: String?): Document?
  fun deleteDocument(id: Int): Boolean
  fun getAllDocuments(): List<Document>
}
