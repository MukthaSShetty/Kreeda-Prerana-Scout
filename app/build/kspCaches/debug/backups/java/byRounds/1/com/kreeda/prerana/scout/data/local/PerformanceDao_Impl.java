package com.kreeda.prerana.scout.data.local;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PerformanceDao_Impl implements PerformanceDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PerformanceEntity> __insertionAdapterOfPerformanceEntity;

  public PerformanceDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPerformanceEntity = new EntityInsertionAdapter<PerformanceEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `performances` (`id`,`athleteId`,`timeMillis`,`distanceMeters`,`dateEpochDay`,`badge`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PerformanceEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getAthleteId());
        statement.bindLong(3, entity.getTimeMillis());
        if (entity.getDistanceMeters() == null) {
          statement.bindNull(4);
        } else {
          statement.bindDouble(4, entity.getDistanceMeters());
        }
        statement.bindLong(5, entity.getDateEpochDay());
        statement.bindString(6, entity.getBadge());
      }
    };
  }

  @Override
  public Object insert(final PerformanceEntity performance,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfPerformanceEntity.insertAndReturnId(performance);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<PerformanceEntity>> observeForAthlete(final long athleteId) {
    final String _sql = "\n"
            + "        SELECT * FROM performances\n"
            + "        WHERE athleteId = ?\n"
            + "        ORDER BY dateEpochDay DESC, id DESC\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, athleteId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"performances"}, new Callable<List<PerformanceEntity>>() {
      @Override
      @NonNull
      public List<PerformanceEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfAthleteId = CursorUtil.getColumnIndexOrThrow(_cursor, "athleteId");
          final int _cursorIndexOfTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "timeMillis");
          final int _cursorIndexOfDistanceMeters = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceMeters");
          final int _cursorIndexOfDateEpochDay = CursorUtil.getColumnIndexOrThrow(_cursor, "dateEpochDay");
          final int _cursorIndexOfBadge = CursorUtil.getColumnIndexOrThrow(_cursor, "badge");
          final List<PerformanceEntity> _result = new ArrayList<PerformanceEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PerformanceEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpAthleteId;
            _tmpAthleteId = _cursor.getLong(_cursorIndexOfAthleteId);
            final long _tmpTimeMillis;
            _tmpTimeMillis = _cursor.getLong(_cursorIndexOfTimeMillis);
            final Double _tmpDistanceMeters;
            if (_cursor.isNull(_cursorIndexOfDistanceMeters)) {
              _tmpDistanceMeters = null;
            } else {
              _tmpDistanceMeters = _cursor.getDouble(_cursorIndexOfDistanceMeters);
            }
            final long _tmpDateEpochDay;
            _tmpDateEpochDay = _cursor.getLong(_cursorIndexOfDateEpochDay);
            final String _tmpBadge;
            _tmpBadge = _cursor.getString(_cursorIndexOfBadge);
            _item = new PerformanceEntity(_tmpId,_tmpAthleteId,_tmpTimeMillis,_tmpDistanceMeters,_tmpDateEpochDay,_tmpBadge);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<PerformanceEntity>> observeForAthleteChronological(final long athleteId) {
    final String _sql = "\n"
            + "        SELECT * FROM performances\n"
            + "        WHERE athleteId = ?\n"
            + "        ORDER BY dateEpochDay ASC, id ASC\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, athleteId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"performances"}, new Callable<List<PerformanceEntity>>() {
      @Override
      @NonNull
      public List<PerformanceEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfAthleteId = CursorUtil.getColumnIndexOrThrow(_cursor, "athleteId");
          final int _cursorIndexOfTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "timeMillis");
          final int _cursorIndexOfDistanceMeters = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceMeters");
          final int _cursorIndexOfDateEpochDay = CursorUtil.getColumnIndexOrThrow(_cursor, "dateEpochDay");
          final int _cursorIndexOfBadge = CursorUtil.getColumnIndexOrThrow(_cursor, "badge");
          final List<PerformanceEntity> _result = new ArrayList<PerformanceEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PerformanceEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpAthleteId;
            _tmpAthleteId = _cursor.getLong(_cursorIndexOfAthleteId);
            final long _tmpTimeMillis;
            _tmpTimeMillis = _cursor.getLong(_cursorIndexOfTimeMillis);
            final Double _tmpDistanceMeters;
            if (_cursor.isNull(_cursorIndexOfDistanceMeters)) {
              _tmpDistanceMeters = null;
            } else {
              _tmpDistanceMeters = _cursor.getDouble(_cursorIndexOfDistanceMeters);
            }
            final long _tmpDateEpochDay;
            _tmpDateEpochDay = _cursor.getLong(_cursorIndexOfDateEpochDay);
            final String _tmpBadge;
            _tmpBadge = _cursor.getString(_cursorIndexOfBadge);
            _item = new PerformanceEntity(_tmpId,_tmpAthleteId,_tmpTimeMillis,_tmpDistanceMeters,_tmpDateEpochDay,_tmpBadge);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<PerformanceDao.LeaderboardRow>> observeLeaderboard() {
    final String _sql = "\n"
            + "        SELECT\n"
            + "            a.id AS athleteId,\n"
            + "            a.name AS athleteName,\n"
            + "            b.bestTimeMillis AS bestTimeMillis,\n"
            + "            p.badge AS bestBadge\n"
            + "        FROM athletes a\n"
            + "        INNER JOIN (\n"
            + "            SELECT athleteId, MIN(timeMillis) AS bestTimeMillis\n"
            + "            FROM performances\n"
            + "            GROUP BY athleteId\n"
            + "        ) b ON b.athleteId = a.id\n"
            + "        INNER JOIN performances p\n"
            + "            ON p.athleteId = b.athleteId\n"
            + "            AND p.timeMillis = b.bestTimeMillis\n"
            + "        GROUP BY a.id, a.name, b.bestTimeMillis\n"
            + "        ORDER BY bestTimeMillis ASC, athleteName COLLATE NOCASE ASC\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"athletes",
        "performances"}, new Callable<List<PerformanceDao.LeaderboardRow>>() {
      @Override
      @NonNull
      public List<PerformanceDao.LeaderboardRow> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfAthleteId = 0;
          final int _cursorIndexOfAthleteName = 1;
          final int _cursorIndexOfBestTimeMillis = 2;
          final int _cursorIndexOfBestBadge = 3;
          final List<PerformanceDao.LeaderboardRow> _result = new ArrayList<PerformanceDao.LeaderboardRow>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PerformanceDao.LeaderboardRow _item;
            final long _tmpAthleteId;
            _tmpAthleteId = _cursor.getLong(_cursorIndexOfAthleteId);
            final String _tmpAthleteName;
            _tmpAthleteName = _cursor.getString(_cursorIndexOfAthleteName);
            final long _tmpBestTimeMillis;
            _tmpBestTimeMillis = _cursor.getLong(_cursorIndexOfBestTimeMillis);
            final String _tmpBestBadge;
            _tmpBestBadge = _cursor.getString(_cursorIndexOfBestBadge);
            _item = new PerformanceDao.LeaderboardRow(_tmpAthleteId,_tmpAthleteName,_tmpBestTimeMillis,_tmpBestBadge);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
