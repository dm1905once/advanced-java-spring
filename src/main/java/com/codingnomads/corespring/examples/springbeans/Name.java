package com.codingnomads.corespring.examples.springbeans;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Name {
    private String fullName;

    public Name(String fullName) {
        this.fullName = fullName;
    }
}
