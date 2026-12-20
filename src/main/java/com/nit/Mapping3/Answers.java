package com.nit.Mapping3;

import java.util.List;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name="ans_value")
@Data
public class Answers {

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    @Column(name="ans_id")
    private int id;

    private String answers;

    @ManyToMany(mappedBy="answers")
    @ToString.Exclude
    private List<Question> question;
}
