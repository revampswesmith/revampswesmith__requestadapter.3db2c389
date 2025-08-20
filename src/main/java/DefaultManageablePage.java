public class DefaultManageablePage implements IManageablePage {
    private boolean isStateless;
    private boolean frozen;
    private int pageId;
    private boolean touched;

    public void detach() {
    }

    public DefaultManageablePage(boolean isStateless, boolean frozen, int pageId, boolean touched) {
        this.isStateless = isStateless;
        this.frozen = frozen;
        this.pageId = pageId;
        this.touched = touched;
    }

    public boolean setFreezePageId(boolean freeze) {
        frozen = freeze;
        return frozen;
    }

    public int getPageId() {
        return pageId;
    }

    public void setTouched() {
        this.touched = true;
    }

    public boolean isTouched() {
        return touched;
    }

    public boolean isPageStateless() {
        return isStateless;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null) return false;
        if (!(o instanceof DefaultManageablePage)) return false;
        DefaultManageablePage other = (DefaultManageablePage) o;
        return isStateless == other.isStateless
                && frozen == other.frozen
                && pageId == other.pageId && touched == other.touched;
    }
}