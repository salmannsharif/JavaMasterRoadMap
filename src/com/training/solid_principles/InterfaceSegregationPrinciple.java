package com.training.solid_principles;

interface Workable {
    void work();
}

interface Eatable {
    void eat();
}

class Developer implements Workable, Eatable {
    public void work() {
        System.out.println("Developer is coding");
    }

    public void eat() {
        System.out.println("Developer is eating");
    }
}
public class InterfaceSegregationPrinciple {
    /**
     * ISP - This principle says we shouldn't force class to implement all methods of interface,
     * Instead we can split methods into separate interface instead of creating one big interface !
     */
}
