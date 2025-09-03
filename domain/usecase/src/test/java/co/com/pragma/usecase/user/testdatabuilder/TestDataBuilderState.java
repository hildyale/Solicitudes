package co.com.pragma.usecase.user.testdatabuilder;

import co.com.pragma.model.state.State;

public class TestDataBuilderState {

    public Long id;
    public String name;
    public String description;

    public TestDataBuilderState() {
        this.id = 1L;
        this.name = "nombre del estado";
        this.description = "descripcion del estado";
    }

    public State build() {
        return new State(id, name, description);
    }
}
