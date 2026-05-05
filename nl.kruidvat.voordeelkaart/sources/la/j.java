package la;

import android.view.ViewGroup;

/* JADX INFO: compiled from: Scene.java */
/* JADX INFO: loaded from: classes3.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewGroup f47121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f47122b;

    public static j b(ViewGroup viewGroup) {
        return (j) viewGroup.getTag(h.f47100c);
    }

    static void c(ViewGroup viewGroup, j jVar) {
        viewGroup.setTag(h.f47100c, jVar);
    }

    public void a() {
        Runnable runnable;
        if (b(this.f47121a) != this || (runnable = this.f47122b) == null) {
            return;
        }
        runnable.run();
    }
}
