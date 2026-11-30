package my_project.model;

public abstract class NetworkComponent extends Component {

    protected boolean isServer(){
        return false;
    }
}
