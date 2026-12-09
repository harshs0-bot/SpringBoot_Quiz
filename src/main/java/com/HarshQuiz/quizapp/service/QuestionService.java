package com.HarshQuiz.quizapp.service;

import com.HarshQuiz.quizapp.model.Question;
import com.HarshQuiz.quizapp.dao.QuestionDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        try {
            return new ResponseEntity<>(questionDao.findByCategory(category), HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        questionDao.save(question);
        try {
            return new ResponseEntity<>("Added Successfully", HttpStatus.CREATED);
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("ERROR!", HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> updateQuestion(Integer id, Question updateQuestion) {
        try{
                return questionDao.findById(id).map(existingQuestion -> {
                            existingQuestion.setQuestionTitle(updateQuestion.getQuestionTitle());
                            existingQuestion.setOption1(updateQuestion.getOption1());
                            existingQuestion.setOption2(updateQuestion.getOption2());
                            existingQuestion.setOption3(updateQuestion.getOption3());
                            existingQuestion.setOption4(updateQuestion.getOption4());
                            existingQuestion.setRightAnswer(updateQuestion.getRightAnswer());
                            existingQuestion.setDifficultyLevel(updateQuestion.getDifficultyLevel());
                            existingQuestion.setCategory(updateQuestion.getCategory());
                    questionDao.save(existingQuestion);
                    return new ResponseEntity<>("Question updated successfully", HttpStatus.OK);
                }).orElseGet(() -> new ResponseEntity<>("Question not found",HttpStatus.NOT_FOUND));

        } catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("Id not found",HttpStatus.BAD_REQUEST);
    public ResponseEntity<String> deleteQuestion(Integer id) {
        questionDao.deleteById(id);
        try{
            return new ResponseEntity<>("Deleted successfully",HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>("Question not found",HttpStatus.NOT_FOUND);

    }
}
