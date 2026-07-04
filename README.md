UI (Activity/Fragment)
│
▼
StudentViewModel
│
▼
StudentRepository
│
▼
ExecutorService / Background Thread
│
▼
StudentDao.insert()



com.jmd.smart_school
│
├── activity
│   ├── AddStudentActivity.java
│   ├── StudentListActivity.java
│   └── StudentDetailActivity.java
│
├── adapter
│   └── StudentAdapter.java
│
├── database
│   │
│   ├── AppDatabase.java
│   ├── DatabaseMigrations.java
│   ├── DatabaseViews.java
│   ├── AppTypeConverters.java
│   │
│   ├── dao
│   │      └── StudentDao.java
│   │
│   └── entity
│          └── StudentEntity.java
│
├── repository
│   └── StudentRepository.java
│
├── view_model
│   └── StudentViewModel.java
│
├── model
│   └── Result.java          ← Generic Success/Error wrapper
│
├── executor
│   └── AppExecutors.java    ← Shared Thread Pool
│
├── utils
│   ├── Constants.java
│   ├── Validator.java
│   └── DateUtils.java
│
└── network               (Future)
├── ApiService.java
└── RetrofitClient.java





User Clicks Save

        │
        ▼

AddStudentActivity

        │

viewModel.insert(student)

        ▼

StudentViewModel

        │

repository.insert(student)

        ▼

StudentRepository

        │

executor.execute()

        ▼

Background Thread

        │

studentDao.insert()

        ▼

Room

        ▼

SQLite

        ▼

Result<Long>

        ▼

MutableLiveData.postValue()

        ▼

Activity receives update

        ▼

Show Toast

Finish Activity







AddStudentActivity
│
▼
StudentViewModel
│
▼
StudentRepository
│
▼
AppExecutors
│
▼
StudentDao
│
▼
Room
│
▼
SQLite
│
▼
MutableLiveData<Long>
│
▼
LiveData<Long>
│
▼
Activity.observe()
