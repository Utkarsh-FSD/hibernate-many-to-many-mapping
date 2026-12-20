package com.nit.Mapping3;

import java.util.List;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name="que_value")
@Data
public class Question {

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    @Column(name="que_id")
    private int id;

    private String quetions;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name="question_answer",
        joinColumns=@JoinColumn(name="que_id"),
        inverseJoinColumns=@JoinColumn(name="ans_id")
    )
    @ToString.Exclude
    private List<Answers> answers;
}
