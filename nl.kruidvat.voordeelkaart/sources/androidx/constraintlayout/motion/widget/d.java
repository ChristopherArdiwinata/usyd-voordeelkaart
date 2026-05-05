package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: Key.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f5327f = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f5328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f5329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f5330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f5331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    HashMap<String, androidx.constraintlayout.widget.a> f5332e;

    public d() {
        int i11 = f5327f;
        this.f5328a = i11;
        this.f5329b = i11;
        this.f5330c = null;
    }

    public abstract void a(HashMap<String, y6.d> map);

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract d clone();

    public d c(d dVar) {
        this.f5328a = dVar.f5328a;
        this.f5329b = dVar.f5329b;
        this.f5330c = dVar.f5330c;
        this.f5331d = dVar.f5331d;
        this.f5332e = dVar.f5332e;
        return this;
    }

    abstract void d(HashSet<String> hashSet);

    abstract void e(Context context, AttributeSet attributeSet);

    boolean f(String str) {
        String str2 = this.f5330c;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    public d h(int i11) {
        this.f5329b = i11;
        return this;
    }

    public void g(HashMap<String, Integer> map) {
    }
}
