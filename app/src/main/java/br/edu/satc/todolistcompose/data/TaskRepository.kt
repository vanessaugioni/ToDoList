package br.edu.satc.todolistcompose.data

class TaskRepository(private val dao: TaskDao) {

    suspend fun getTasks(): List<TaskEntity> {
        return dao.getAllTasks()
    }

    suspend fun insert(task: TaskEntity) {
        dao.insert(task)
    }

    suspend fun update(task: TaskEntity) {
        dao.update(task)
    }

    suspend fun delete(task: TaskEntity) {
        dao.delete(task)
    }
}