package br.com.learnenglish.model.entity;

import br.com.learnenglish.model.enums.Level;
import jakarta.persistence.*;

@Entity
@Table(name = "phase")
public class Phase {

    @Id
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private Level level;

    @Column(nullable = false, unique = true)
    private int position;

    @Column(nullable = false, length = 60)
    private String title;

    @Column(nullable = false, length = 16)
    private String icon;

    protected Phase() {
    }

    public Long getId() { return id; }
    public Level getLevel() { return level; }
    public int getPosition() { return position; }
    public String getTitle() { return title; }
    public String getIcon() { return icon; }
}
