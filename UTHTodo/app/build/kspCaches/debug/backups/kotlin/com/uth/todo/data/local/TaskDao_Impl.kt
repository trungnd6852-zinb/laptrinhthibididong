package com.uth.todo.`data`.local

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.uth.todo.`data`.model.SubTask
import com.uth.todo.`data`.model.Task
import com.uth.todo.`data`.model.TaskGroup
import com.uth.todo.`data`.model.TaskPriority
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.IllegalArgumentException
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class TaskDao_Impl(
  __db: RoomDatabase,
) : TaskDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfTask: EntityInsertAdapter<Task>

  private val __insertAdapterOfSubTask: EntityInsertAdapter<SubTask>

  private val __deleteAdapterOfTask: EntityDeleteOrUpdateAdapter<Task>

  private val __deleteAdapterOfSubTask: EntityDeleteOrUpdateAdapter<SubTask>

  private val __updateAdapterOfTask: EntityDeleteOrUpdateAdapter<Task>

  private val __updateAdapterOfSubTask: EntityDeleteOrUpdateAdapter<SubTask>
  init {
    this.__db = __db
    this.__insertAdapterOfTask = object : EntityInsertAdapter<Task>() {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `tasks` (`id`,`title`,`note`,`group`,`date`,`time`,`isReminderOn`,`reminderMinutesBefore`,`priority`,`isCompleted`,`repeatType`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: Task) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.title)
        statement.bindText(3, entity.note)
        statement.bindText(4, __TaskGroup_enumToString(entity.group))
        statement.bindText(5, entity.date)
        statement.bindText(6, entity.time)
        val _tmp: Int = if (entity.isReminderOn) 1 else 0
        statement.bindLong(7, _tmp.toLong())
        statement.bindLong(8, entity.reminderMinutesBefore.toLong())
        statement.bindText(9, __TaskPriority_enumToString(entity.priority))
        val _tmp_1: Int = if (entity.isCompleted) 1 else 0
        statement.bindLong(10, _tmp_1.toLong())
        statement.bindText(11, entity.repeatType)
        statement.bindLong(12, entity.createdAt)
      }
    }
    this.__insertAdapterOfSubTask = object : EntityInsertAdapter<SubTask>() {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `subtasks` (`id`,`taskId`,`title`,`isCompleted`) VALUES (nullif(?, 0),?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: SubTask) {
        statement.bindLong(1, entity.id)
        statement.bindLong(2, entity.taskId)
        statement.bindText(3, entity.title)
        val _tmp: Int = if (entity.isCompleted) 1 else 0
        statement.bindLong(4, _tmp.toLong())
      }
    }
    this.__deleteAdapterOfTask = object : EntityDeleteOrUpdateAdapter<Task>() {
      protected override fun createQuery(): String = "DELETE FROM `tasks` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: Task) {
        statement.bindLong(1, entity.id)
      }
    }
    this.__deleteAdapterOfSubTask = object : EntityDeleteOrUpdateAdapter<SubTask>() {
      protected override fun createQuery(): String = "DELETE FROM `subtasks` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: SubTask) {
        statement.bindLong(1, entity.id)
      }
    }
    this.__updateAdapterOfTask = object : EntityDeleteOrUpdateAdapter<Task>() {
      protected override fun createQuery(): String =
          "UPDATE OR ABORT `tasks` SET `id` = ?,`title` = ?,`note` = ?,`group` = ?,`date` = ?,`time` = ?,`isReminderOn` = ?,`reminderMinutesBefore` = ?,`priority` = ?,`isCompleted` = ?,`repeatType` = ?,`createdAt` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: Task) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.title)
        statement.bindText(3, entity.note)
        statement.bindText(4, __TaskGroup_enumToString(entity.group))
        statement.bindText(5, entity.date)
        statement.bindText(6, entity.time)
        val _tmp: Int = if (entity.isReminderOn) 1 else 0
        statement.bindLong(7, _tmp.toLong())
        statement.bindLong(8, entity.reminderMinutesBefore.toLong())
        statement.bindText(9, __TaskPriority_enumToString(entity.priority))
        val _tmp_1: Int = if (entity.isCompleted) 1 else 0
        statement.bindLong(10, _tmp_1.toLong())
        statement.bindText(11, entity.repeatType)
        statement.bindLong(12, entity.createdAt)
        statement.bindLong(13, entity.id)
      }
    }
    this.__updateAdapterOfSubTask = object : EntityDeleteOrUpdateAdapter<SubTask>() {
      protected override fun createQuery(): String =
          "UPDATE OR ABORT `subtasks` SET `id` = ?,`taskId` = ?,`title` = ?,`isCompleted` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: SubTask) {
        statement.bindLong(1, entity.id)
        statement.bindLong(2, entity.taskId)
        statement.bindText(3, entity.title)
        val _tmp: Int = if (entity.isCompleted) 1 else 0
        statement.bindLong(4, _tmp.toLong())
        statement.bindLong(5, entity.id)
      }
    }
  }

  public override suspend fun insertTask(task: Task): Long = performSuspending(__db, false, true) {
      _connection ->
    val _result: Long = __insertAdapterOfTask.insertAndReturnId(_connection, task)
    _result
  }

  public override suspend fun insertSubTask(subTask: SubTask): Long = performSuspending(__db, false,
      true) { _connection ->
    val _result: Long = __insertAdapterOfSubTask.insertAndReturnId(_connection, subTask)
    _result
  }

  public override suspend fun deleteTask(task: Task): Unit = performSuspending(__db, false, true) {
      _connection ->
    __deleteAdapterOfTask.handle(_connection, task)
  }

  public override suspend fun deleteSubTask(subTask: SubTask): Unit = performSuspending(__db, false,
      true) { _connection ->
    __deleteAdapterOfSubTask.handle(_connection, subTask)
  }

  public override suspend fun updateTask(task: Task): Unit = performSuspending(__db, false, true) {
      _connection ->
    __updateAdapterOfTask.handle(_connection, task)
  }

  public override suspend fun updateSubTask(subTask: SubTask): Unit = performSuspending(__db, false,
      true) { _connection ->
    __updateAdapterOfSubTask.handle(_connection, subTask)
  }

  public override fun getAllTasks(): Flow<List<Task>> {
    val _sql: String = "SELECT * FROM tasks ORDER BY date ASC, time ASC"
    return createFlow(__db, false, arrayOf("tasks")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfNote: Int = getColumnIndexOrThrow(_stmt, "note")
        val _columnIndexOfGroup: Int = getColumnIndexOrThrow(_stmt, "group")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfTime: Int = getColumnIndexOrThrow(_stmt, "time")
        val _columnIndexOfIsReminderOn: Int = getColumnIndexOrThrow(_stmt, "isReminderOn")
        val _columnIndexOfReminderMinutesBefore: Int = getColumnIndexOrThrow(_stmt,
            "reminderMinutesBefore")
        val _columnIndexOfPriority: Int = getColumnIndexOrThrow(_stmt, "priority")
        val _columnIndexOfIsCompleted: Int = getColumnIndexOrThrow(_stmt, "isCompleted")
        val _columnIndexOfRepeatType: Int = getColumnIndexOrThrow(_stmt, "repeatType")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: MutableList<Task> = mutableListOf()
        while (_stmt.step()) {
          val _item: Task
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpNote: String
          _tmpNote = _stmt.getText(_columnIndexOfNote)
          val _tmpGroup: TaskGroup
          _tmpGroup = __TaskGroup_stringToEnum(_stmt.getText(_columnIndexOfGroup))
          val _tmpDate: String
          _tmpDate = _stmt.getText(_columnIndexOfDate)
          val _tmpTime: String
          _tmpTime = _stmt.getText(_columnIndexOfTime)
          val _tmpIsReminderOn: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsReminderOn).toInt()
          _tmpIsReminderOn = _tmp != 0
          val _tmpReminderMinutesBefore: Int
          _tmpReminderMinutesBefore = _stmt.getLong(_columnIndexOfReminderMinutesBefore).toInt()
          val _tmpPriority: TaskPriority
          _tmpPriority = __TaskPriority_stringToEnum(_stmt.getText(_columnIndexOfPriority))
          val _tmpIsCompleted: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfIsCompleted).toInt()
          _tmpIsCompleted = _tmp_1 != 0
          val _tmpRepeatType: String
          _tmpRepeatType = _stmt.getText(_columnIndexOfRepeatType)
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _item =
              Task(_tmpId,_tmpTitle,_tmpNote,_tmpGroup,_tmpDate,_tmpTime,_tmpIsReminderOn,_tmpReminderMinutesBefore,_tmpPriority,_tmpIsCompleted,_tmpRepeatType,_tmpCreatedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getPendingTasks(): Flow<List<Task>> {
    val _sql: String = "SELECT * FROM tasks WHERE isCompleted = 0 ORDER BY date ASC, time ASC"
    return createFlow(__db, false, arrayOf("tasks")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfNote: Int = getColumnIndexOrThrow(_stmt, "note")
        val _columnIndexOfGroup: Int = getColumnIndexOrThrow(_stmt, "group")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfTime: Int = getColumnIndexOrThrow(_stmt, "time")
        val _columnIndexOfIsReminderOn: Int = getColumnIndexOrThrow(_stmt, "isReminderOn")
        val _columnIndexOfReminderMinutesBefore: Int = getColumnIndexOrThrow(_stmt,
            "reminderMinutesBefore")
        val _columnIndexOfPriority: Int = getColumnIndexOrThrow(_stmt, "priority")
        val _columnIndexOfIsCompleted: Int = getColumnIndexOrThrow(_stmt, "isCompleted")
        val _columnIndexOfRepeatType: Int = getColumnIndexOrThrow(_stmt, "repeatType")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: MutableList<Task> = mutableListOf()
        while (_stmt.step()) {
          val _item: Task
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpNote: String
          _tmpNote = _stmt.getText(_columnIndexOfNote)
          val _tmpGroup: TaskGroup
          _tmpGroup = __TaskGroup_stringToEnum(_stmt.getText(_columnIndexOfGroup))
          val _tmpDate: String
          _tmpDate = _stmt.getText(_columnIndexOfDate)
          val _tmpTime: String
          _tmpTime = _stmt.getText(_columnIndexOfTime)
          val _tmpIsReminderOn: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsReminderOn).toInt()
          _tmpIsReminderOn = _tmp != 0
          val _tmpReminderMinutesBefore: Int
          _tmpReminderMinutesBefore = _stmt.getLong(_columnIndexOfReminderMinutesBefore).toInt()
          val _tmpPriority: TaskPriority
          _tmpPriority = __TaskPriority_stringToEnum(_stmt.getText(_columnIndexOfPriority))
          val _tmpIsCompleted: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfIsCompleted).toInt()
          _tmpIsCompleted = _tmp_1 != 0
          val _tmpRepeatType: String
          _tmpRepeatType = _stmt.getText(_columnIndexOfRepeatType)
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _item =
              Task(_tmpId,_tmpTitle,_tmpNote,_tmpGroup,_tmpDate,_tmpTime,_tmpIsReminderOn,_tmpReminderMinutesBefore,_tmpPriority,_tmpIsCompleted,_tmpRepeatType,_tmpCreatedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getCompletedTasks(): Flow<List<Task>> {
    val _sql: String = "SELECT * FROM tasks WHERE isCompleted = 1 ORDER BY date DESC, time DESC"
    return createFlow(__db, false, arrayOf("tasks")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfNote: Int = getColumnIndexOrThrow(_stmt, "note")
        val _columnIndexOfGroup: Int = getColumnIndexOrThrow(_stmt, "group")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfTime: Int = getColumnIndexOrThrow(_stmt, "time")
        val _columnIndexOfIsReminderOn: Int = getColumnIndexOrThrow(_stmt, "isReminderOn")
        val _columnIndexOfReminderMinutesBefore: Int = getColumnIndexOrThrow(_stmt,
            "reminderMinutesBefore")
        val _columnIndexOfPriority: Int = getColumnIndexOrThrow(_stmt, "priority")
        val _columnIndexOfIsCompleted: Int = getColumnIndexOrThrow(_stmt, "isCompleted")
        val _columnIndexOfRepeatType: Int = getColumnIndexOrThrow(_stmt, "repeatType")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: MutableList<Task> = mutableListOf()
        while (_stmt.step()) {
          val _item: Task
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpNote: String
          _tmpNote = _stmt.getText(_columnIndexOfNote)
          val _tmpGroup: TaskGroup
          _tmpGroup = __TaskGroup_stringToEnum(_stmt.getText(_columnIndexOfGroup))
          val _tmpDate: String
          _tmpDate = _stmt.getText(_columnIndexOfDate)
          val _tmpTime: String
          _tmpTime = _stmt.getText(_columnIndexOfTime)
          val _tmpIsReminderOn: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsReminderOn).toInt()
          _tmpIsReminderOn = _tmp != 0
          val _tmpReminderMinutesBefore: Int
          _tmpReminderMinutesBefore = _stmt.getLong(_columnIndexOfReminderMinutesBefore).toInt()
          val _tmpPriority: TaskPriority
          _tmpPriority = __TaskPriority_stringToEnum(_stmt.getText(_columnIndexOfPriority))
          val _tmpIsCompleted: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfIsCompleted).toInt()
          _tmpIsCompleted = _tmp_1 != 0
          val _tmpRepeatType: String
          _tmpRepeatType = _stmt.getText(_columnIndexOfRepeatType)
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _item =
              Task(_tmpId,_tmpTitle,_tmpNote,_tmpGroup,_tmpDate,_tmpTime,_tmpIsReminderOn,_tmpReminderMinutesBefore,_tmpPriority,_tmpIsCompleted,_tmpRepeatType,_tmpCreatedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getTasksByDate(date: String): Flow<List<Task>> {
    val _sql: String = "SELECT * FROM tasks WHERE date = ? ORDER BY time ASC"
    return createFlow(__db, false, arrayOf("tasks")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, date)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfNote: Int = getColumnIndexOrThrow(_stmt, "note")
        val _columnIndexOfGroup: Int = getColumnIndexOrThrow(_stmt, "group")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfTime: Int = getColumnIndexOrThrow(_stmt, "time")
        val _columnIndexOfIsReminderOn: Int = getColumnIndexOrThrow(_stmt, "isReminderOn")
        val _columnIndexOfReminderMinutesBefore: Int = getColumnIndexOrThrow(_stmt,
            "reminderMinutesBefore")
        val _columnIndexOfPriority: Int = getColumnIndexOrThrow(_stmt, "priority")
        val _columnIndexOfIsCompleted: Int = getColumnIndexOrThrow(_stmt, "isCompleted")
        val _columnIndexOfRepeatType: Int = getColumnIndexOrThrow(_stmt, "repeatType")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: MutableList<Task> = mutableListOf()
        while (_stmt.step()) {
          val _item: Task
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpNote: String
          _tmpNote = _stmt.getText(_columnIndexOfNote)
          val _tmpGroup: TaskGroup
          _tmpGroup = __TaskGroup_stringToEnum(_stmt.getText(_columnIndexOfGroup))
          val _tmpDate: String
          _tmpDate = _stmt.getText(_columnIndexOfDate)
          val _tmpTime: String
          _tmpTime = _stmt.getText(_columnIndexOfTime)
          val _tmpIsReminderOn: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsReminderOn).toInt()
          _tmpIsReminderOn = _tmp != 0
          val _tmpReminderMinutesBefore: Int
          _tmpReminderMinutesBefore = _stmt.getLong(_columnIndexOfReminderMinutesBefore).toInt()
          val _tmpPriority: TaskPriority
          _tmpPriority = __TaskPriority_stringToEnum(_stmt.getText(_columnIndexOfPriority))
          val _tmpIsCompleted: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfIsCompleted).toInt()
          _tmpIsCompleted = _tmp_1 != 0
          val _tmpRepeatType: String
          _tmpRepeatType = _stmt.getText(_columnIndexOfRepeatType)
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _item =
              Task(_tmpId,_tmpTitle,_tmpNote,_tmpGroup,_tmpDate,_tmpTime,_tmpIsReminderOn,_tmpReminderMinutesBefore,_tmpPriority,_tmpIsCompleted,_tmpRepeatType,_tmpCreatedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getTasksByGroup(group: String): Flow<List<Task>> {
    val _sql: String = "SELECT * FROM tasks WHERE `group` = ? ORDER BY date ASC, time ASC"
    return createFlow(__db, false, arrayOf("tasks")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, group)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfNote: Int = getColumnIndexOrThrow(_stmt, "note")
        val _columnIndexOfGroup: Int = getColumnIndexOrThrow(_stmt, "group")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfTime: Int = getColumnIndexOrThrow(_stmt, "time")
        val _columnIndexOfIsReminderOn: Int = getColumnIndexOrThrow(_stmt, "isReminderOn")
        val _columnIndexOfReminderMinutesBefore: Int = getColumnIndexOrThrow(_stmt,
            "reminderMinutesBefore")
        val _columnIndexOfPriority: Int = getColumnIndexOrThrow(_stmt, "priority")
        val _columnIndexOfIsCompleted: Int = getColumnIndexOrThrow(_stmt, "isCompleted")
        val _columnIndexOfRepeatType: Int = getColumnIndexOrThrow(_stmt, "repeatType")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: MutableList<Task> = mutableListOf()
        while (_stmt.step()) {
          val _item: Task
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpNote: String
          _tmpNote = _stmt.getText(_columnIndexOfNote)
          val _tmpGroup: TaskGroup
          _tmpGroup = __TaskGroup_stringToEnum(_stmt.getText(_columnIndexOfGroup))
          val _tmpDate: String
          _tmpDate = _stmt.getText(_columnIndexOfDate)
          val _tmpTime: String
          _tmpTime = _stmt.getText(_columnIndexOfTime)
          val _tmpIsReminderOn: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsReminderOn).toInt()
          _tmpIsReminderOn = _tmp != 0
          val _tmpReminderMinutesBefore: Int
          _tmpReminderMinutesBefore = _stmt.getLong(_columnIndexOfReminderMinutesBefore).toInt()
          val _tmpPriority: TaskPriority
          _tmpPriority = __TaskPriority_stringToEnum(_stmt.getText(_columnIndexOfPriority))
          val _tmpIsCompleted: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfIsCompleted).toInt()
          _tmpIsCompleted = _tmp_1 != 0
          val _tmpRepeatType: String
          _tmpRepeatType = _stmt.getText(_columnIndexOfRepeatType)
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _item =
              Task(_tmpId,_tmpTitle,_tmpNote,_tmpGroup,_tmpDate,_tmpTime,_tmpIsReminderOn,_tmpReminderMinutesBefore,_tmpPriority,_tmpIsCompleted,_tmpRepeatType,_tmpCreatedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getTaskById(id: Long): Task? {
    val _sql: String = "SELECT * FROM tasks WHERE id = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfNote: Int = getColumnIndexOrThrow(_stmt, "note")
        val _columnIndexOfGroup: Int = getColumnIndexOrThrow(_stmt, "group")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfTime: Int = getColumnIndexOrThrow(_stmt, "time")
        val _columnIndexOfIsReminderOn: Int = getColumnIndexOrThrow(_stmt, "isReminderOn")
        val _columnIndexOfReminderMinutesBefore: Int = getColumnIndexOrThrow(_stmt,
            "reminderMinutesBefore")
        val _columnIndexOfPriority: Int = getColumnIndexOrThrow(_stmt, "priority")
        val _columnIndexOfIsCompleted: Int = getColumnIndexOrThrow(_stmt, "isCompleted")
        val _columnIndexOfRepeatType: Int = getColumnIndexOrThrow(_stmt, "repeatType")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: Task?
        if (_stmt.step()) {
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpNote: String
          _tmpNote = _stmt.getText(_columnIndexOfNote)
          val _tmpGroup: TaskGroup
          _tmpGroup = __TaskGroup_stringToEnum(_stmt.getText(_columnIndexOfGroup))
          val _tmpDate: String
          _tmpDate = _stmt.getText(_columnIndexOfDate)
          val _tmpTime: String
          _tmpTime = _stmt.getText(_columnIndexOfTime)
          val _tmpIsReminderOn: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsReminderOn).toInt()
          _tmpIsReminderOn = _tmp != 0
          val _tmpReminderMinutesBefore: Int
          _tmpReminderMinutesBefore = _stmt.getLong(_columnIndexOfReminderMinutesBefore).toInt()
          val _tmpPriority: TaskPriority
          _tmpPriority = __TaskPriority_stringToEnum(_stmt.getText(_columnIndexOfPriority))
          val _tmpIsCompleted: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfIsCompleted).toInt()
          _tmpIsCompleted = _tmp_1 != 0
          val _tmpRepeatType: String
          _tmpRepeatType = _stmt.getText(_columnIndexOfRepeatType)
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _result =
              Task(_tmpId,_tmpTitle,_tmpNote,_tmpGroup,_tmpDate,_tmpTime,_tmpIsReminderOn,_tmpReminderMinutesBefore,_tmpPriority,_tmpIsCompleted,_tmpRepeatType,_tmpCreatedAt)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getCompletedCount(): Flow<Int> {
    val _sql: String = "SELECT COUNT(*) FROM tasks WHERE isCompleted = 1"
    return createFlow(__db, false, arrayOf("tasks")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getTotalCount(): Flow<Int> {
    val _sql: String = "SELECT COUNT(*) FROM tasks"
    return createFlow(__db, false, arrayOf("tasks")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getCompletedCountByDate(date: String): Flow<Int> {
    val _sql: String = "SELECT COUNT(*) FROM tasks WHERE date = ? AND isCompleted = 1"
    return createFlow(__db, false, arrayOf("tasks")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, date)
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getTotalCountByDate(date: String): Flow<Int> {
    val _sql: String = "SELECT COUNT(*) FROM tasks WHERE date = ?"
    return createFlow(__db, false, arrayOf("tasks")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, date)
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getSubTasksByTaskId(taskId: Long): Flow<List<SubTask>> {
    val _sql: String = "SELECT * FROM subtasks WHERE taskId = ? ORDER BY id ASC"
    return createFlow(__db, false, arrayOf("subtasks")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, taskId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTaskId: Int = getColumnIndexOrThrow(_stmt, "taskId")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfIsCompleted: Int = getColumnIndexOrThrow(_stmt, "isCompleted")
        val _result: MutableList<SubTask> = mutableListOf()
        while (_stmt.step()) {
          val _item: SubTask
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTaskId: Long
          _tmpTaskId = _stmt.getLong(_columnIndexOfTaskId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpIsCompleted: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsCompleted).toInt()
          _tmpIsCompleted = _tmp != 0
          _item = SubTask(_tmpId,_tmpTaskId,_tmpTitle,_tmpIsCompleted)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getSubTaskCount(taskId: Long): Flow<Int> {
    val _sql: String = "SELECT COUNT(*) FROM subtasks WHERE taskId = ?"
    return createFlow(__db, false, arrayOf("subtasks")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, taskId)
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getCompletedSubTaskCount(taskId: Long): Flow<Int> {
    val _sql: String = "SELECT COUNT(*) FROM subtasks WHERE taskId = ? AND isCompleted = 1"
    return createFlow(__db, false, arrayOf("subtasks")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, taskId)
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  private fun __TaskGroup_enumToString(_value: TaskGroup): String = when (_value) {
    TaskGroup.HOC_TAP -> "HOC_TAP"
    TaskGroup.CUOC_SONG -> "CUOC_SONG"
  }

  private fun __TaskPriority_enumToString(_value: TaskPriority): String = when (_value) {
    TaskPriority.THAP -> "THAP"
    TaskPriority.VUA -> "VUA"
    TaskPriority.CAO -> "CAO"
  }

  private fun __TaskGroup_stringToEnum(_value: String): TaskGroup = when (_value) {
    "HOC_TAP" -> TaskGroup.HOC_TAP
    "CUOC_SONG" -> TaskGroup.CUOC_SONG
    else -> throw IllegalArgumentException("Can't convert value to enum, unknown value: " + _value)
  }

  private fun __TaskPriority_stringToEnum(_value: String): TaskPriority = when (_value) {
    "THAP" -> TaskPriority.THAP
    "VUA" -> TaskPriority.VUA
    "CAO" -> TaskPriority.CAO
    else -> throw IllegalArgumentException("Can't convert value to enum, unknown value: " + _value)
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
