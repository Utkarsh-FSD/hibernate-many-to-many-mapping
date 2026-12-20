package com.nit.Mapping3;

import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class MultipleChoice {

    public static void main(String[] args) {

        Question question1 = new Question();
        question1.setQuetions("What is Hibernate");

        Question question2 = new Question();
        question2.setQuetions("What is JPA");

        Answers answer1 = new Answers();
        answer1.setAnswers("Hibernate is ORM framework!");

        Answers answers2 = new Answers();
        answers2.setAnswers("JPA provide a set of rules which is followed by Hibernate");

        Answers answer3 = new Answers();
        answer3.setAnswers("Hibernate is Framework which deal with database");

        List<Answers> ansList1 = new ArrayList<>();
        ansList1.add(answer1);
        ansList1.add(answers2);
        ansList1.add(answer3);

        question1.setAnswers(ansList1);

        List<Answers> ansList2 = new ArrayList<>();
        ansList2.add(answers2);

        question2.setAnswers(ansList2);

        Session currentSession =
                ConnectionEstablisher.getConnection().openSession();

        Transaction transaction =
                currentSession.beginTransaction();

        currentSession.persist(question1);
        currentSession.persist(question2);
        currentSession.persist(answer1);
        currentSession.persist(answers2);
        currentSession.persist(answer3);

        transaction.commit();
        currentSession.close();
        System.out.println("Data saved successfully!");
    }
}
