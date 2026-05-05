package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: TintContextWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class p0 extends ContextWrapper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f3688c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ArrayList<WeakReference<p0>> f3689d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f3690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources.Theme f3691b;

    private p0(@NonNull Context context) {
        super(context);
        if (!c1.c()) {
            this.f3690a = new r0(this, context.getResources());
            this.f3691b = null;
            return;
        }
        c1 c1Var = new c1(this, context.getResources());
        this.f3690a = c1Var;
        Resources.Theme themeNewTheme = c1Var.newTheme();
        this.f3691b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    private static boolean a(@NonNull Context context) {
        return ((context instanceof p0) || (context.getResources() instanceof r0) || (context.getResources() instanceof c1) || !c1.c()) ? false : true;
    }

    public static Context b(@NonNull Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f3688c) {
            try {
                ArrayList<WeakReference<p0>> arrayList = f3689d;
                if (arrayList == null) {
                    f3689d = new ArrayList<>();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference<p0> weakReference = f3689d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f3689d.remove(size);
                        }
                    }
                    for (int size2 = f3689d.size() - 1; size2 >= 0; size2--) {
                        WeakReference<p0> weakReference2 = f3689d.get(size2);
                        p0 p0Var = weakReference2 != null ? weakReference2.get() : null;
                        if (p0Var != null && p0Var.getBaseContext() == context) {
                            return p0Var;
                        }
                    }
                }
                p0 p0Var2 = new p0(context);
                f3689d.add(new WeakReference<>(p0Var2));
                return p0Var2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f3690a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f3690a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f3691b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i11) {
        Resources.Theme theme = this.f3691b;
        if (theme == null) {
            super.setTheme(i11);
        } else {
            theme.applyStyle(i11, true);
        }
    }
}
