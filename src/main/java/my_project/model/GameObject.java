package my_project.model;

import KAGO_framework.model.GraphicalObject;
import KAGO_framework.model.abitur.datenstrukturen.List;
import KAGO_framework.view.DrawTool;

public abstract class GameObject extends GraphicalObject {
    private GameObject parent;
    private List<Component> components;
    public GameObject() {
        components = new List();
    }
    @Override
    public void update(double dt){
        components.toFirst();
        while(components.hasAccess()){
            components.getContent().update(dt);
            components.next();
        }
    }
    @Override
    public void draw(DrawTool drawTool){
        components.toFirst();
        while(components.hasAccess()){
            components.getContent().draw(drawTool);
            components.next();
        }
    }
    public <T extends Component> T getComponentByType(Class<T> componentType){
        components.toFirst();
        while(components.hasAccess()){
            if(components.getContent().getClass() == componentType){
                return (T) components.getContent();
            }
        }
        return null;
    }
}
