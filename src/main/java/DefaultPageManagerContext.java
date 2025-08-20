import java.io.Serializable;

public class DefaultPageManagerContext implements IPageManagerContext {
    private Object data;
    private Map<String, Serializable> sessionKeys;
    private String sessionId;

    public void setRequestData(Object data) {
        this.data = data;
    }

    public Object getRequestData() {
        return this.data;
    }

    public void setSessionAttribute(String key, Serializable value) {
        sessionKeys.put(key ,value);
    }

    public Serializable getSessionAttribute(String key) {
        return sessionKeys.get(key);
    }

    public void bind() {}

    public String getSessionId() {
        return sessionId;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof DefaultPageManagerContext))
            return false;
        DefaultPageManagerContext other = (DefaultPageManagerContext) o;
        return data == other.data && sessionKeys == other.sessionKeys && Utils.obj_equals(sessionId, other.sessionId);
    }

}