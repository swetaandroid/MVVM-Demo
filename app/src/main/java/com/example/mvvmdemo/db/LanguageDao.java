package com.example.mvvmdemo.db;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.example.mvvmdemo.model.Language;
import java.util.List;
import kotlinx.coroutines.flow.Flow;

@Dao
public interface LanguageDao {
    @Query("SELECT * FROM languages")
    Flow<List<Language>> getAllLanguages();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertLanguages(List<Language> languages);

    @Query("DELETE FROM languages")
    void deleteAllLanguages();
}
