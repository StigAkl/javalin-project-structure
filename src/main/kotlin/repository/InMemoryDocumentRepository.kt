package result.repository

import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicInteger
import result.models.Document

class InMemoryDocumentRepository : DocumentRepository {

  var idSeq = AtomicInteger(2)
  private val documents =
          ConcurrentHashMap(
                  mutableMapOf(
                          1 to Document(1, "Doc1", "Content1"),
                          2 to Document(2, "Doc2", "Content2")
                  )
          )

  override fun getDocumentById(id: Int): Document? {
    return documents.get(id)
  }

  override fun createDocument(title: String, content: String): Document {
    val id = idSeq.incrementAndGet()
    val document = Document(id, title, content)
    documents.set(id, document)
    return document
  }

  override fun updateDocument(id: Int, title: String?, content: String?): Document? {
    val existingDocument = documents[id] ?: return null
    val updatedDocument =
            Document(id, title ?: existingDocument.title, content ?: existingDocument.content)
    documents.set(id, updatedDocument)
    return updatedDocument
  }

  override fun deleteDocument(id: Int): Boolean {
    val deletedDocument = documents.remove(id)
    return deletedDocument != null
  }

  override fun getAllDocuments(): List<Document> {
    return documents.values.toList()
  }
}
