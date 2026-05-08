package com.kreeda.prerana.scout.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile AthleteDao _athleteDao;

  private volatile PerformanceDao _performanceDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(3) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `athletes` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `age` INTEGER NOT NULL, `gender` TEXT NOT NULL, `primarySport` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `performances` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `athleteId` INTEGER NOT NULL, `timeMillis` INTEGER NOT NULL, `distanceMeters` REAL, `dateEpochDay` INTEGER NOT NULL, `badge` TEXT NOT NULL, FOREIGN KEY(`athleteId`) REFERENCES `athletes`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_performances_athleteId` ON `performances` (`athleteId`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_performances_dateEpochDay` ON `performances` (`dateEpochDay`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a3d2c37f84f9e25f435a5d3d7202e460')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `athletes`");
        db.execSQL("DROP TABLE IF EXISTS `performances`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsAthletes = new HashMap<String, TableInfo.Column>(5);
        _columnsAthletes.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAthletes.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAthletes.put("age", new TableInfo.Column("age", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAthletes.put("gender", new TableInfo.Column("gender", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAthletes.put("primarySport", new TableInfo.Column("primarySport", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAthletes = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAthletes = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAthletes = new TableInfo("athletes", _columnsAthletes, _foreignKeysAthletes, _indicesAthletes);
        final TableInfo _existingAthletes = TableInfo.read(db, "athletes");
        if (!_infoAthletes.equals(_existingAthletes)) {
          return new RoomOpenHelper.ValidationResult(false, "athletes(com.kreeda.prerana.scout.data.local.AthleteEntity).\n"
                  + " Expected:\n" + _infoAthletes + "\n"
                  + " Found:\n" + _existingAthletes);
        }
        final HashMap<String, TableInfo.Column> _columnsPerformances = new HashMap<String, TableInfo.Column>(6);
        _columnsPerformances.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformances.put("athleteId", new TableInfo.Column("athleteId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformances.put("timeMillis", new TableInfo.Column("timeMillis", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformances.put("distanceMeters", new TableInfo.Column("distanceMeters", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformances.put("dateEpochDay", new TableInfo.Column("dateEpochDay", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPerformances.put("badge", new TableInfo.Column("badge", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPerformances = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysPerformances.add(new TableInfo.ForeignKey("athletes", "CASCADE", "NO ACTION", Arrays.asList("athleteId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesPerformances = new HashSet<TableInfo.Index>(2);
        _indicesPerformances.add(new TableInfo.Index("index_performances_athleteId", false, Arrays.asList("athleteId"), Arrays.asList("ASC")));
        _indicesPerformances.add(new TableInfo.Index("index_performances_dateEpochDay", false, Arrays.asList("dateEpochDay"), Arrays.asList("ASC")));
        final TableInfo _infoPerformances = new TableInfo("performances", _columnsPerformances, _foreignKeysPerformances, _indicesPerformances);
        final TableInfo _existingPerformances = TableInfo.read(db, "performances");
        if (!_infoPerformances.equals(_existingPerformances)) {
          return new RoomOpenHelper.ValidationResult(false, "performances(com.kreeda.prerana.scout.data.local.PerformanceEntity).\n"
                  + " Expected:\n" + _infoPerformances + "\n"
                  + " Found:\n" + _existingPerformances);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "a3d2c37f84f9e25f435a5d3d7202e460", "b7005179a1fe50686a7ad1d0ee48f45e");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "athletes","performances");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `athletes`");
      _db.execSQL("DELETE FROM `performances`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(AthleteDao.class, AthleteDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PerformanceDao.class, PerformanceDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public AthleteDao athleteDao() {
    if (_athleteDao != null) {
      return _athleteDao;
    } else {
      synchronized(this) {
        if(_athleteDao == null) {
          _athleteDao = new AthleteDao_Impl(this);
        }
        return _athleteDao;
      }
    }
  }

  @Override
  public PerformanceDao performanceDao() {
    if (_performanceDao != null) {
      return _performanceDao;
    } else {
      synchronized(this) {
        if(_performanceDao == null) {
          _performanceDao = new PerformanceDao_Impl(this);
        }
        return _performanceDao;
      }
    }
  }
}
