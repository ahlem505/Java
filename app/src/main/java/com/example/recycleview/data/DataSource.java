package com.example.recycleview.data;

import com.example.recycleview.model.Word;

import java.util.LinkedList;
import java.util.List;

public class DataSource {
    public DataSource(){}
    public List<Word> loadWords(){
        LinkedList<Word> wordList = new LinkedList<>();
        for (int i = 0; i < 20; i++) {
            wordList.addLast(new Word("Word " + i));
        }
        return wordList;
    }
}
