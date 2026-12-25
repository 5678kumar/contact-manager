
package com.arul.contactmanager.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "contact_relationships")
public class ContactRelationship {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "contact_a_id", nullable = false)
    private Contact contactA;

    @ManyToOne
    @JoinColumn(name = "contact_b_id", nullable = false)
    private Contact contactB;

    @Column(nullable = false)
    private int weight;

    public ContactRelationship() {
    }

    public ContactRelationship(
            Contact contactA,
            Contact contactB,
            int weight) {

        this.contactA = contactA;
        this.contactB = contactB;
        this.weight = weight;
    }

    public Long getId() {
        return id;
    }

    public Contact getContactA() {
        return contactA;
    }

    public void setContactA(Contact contactA) {
        this.contactA = contactA;
    }

    public Contact getContactB() {
        return contactB;
    }

    public void setContactB(Contact contactB) {
        this.contactB = contactB;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }
}
