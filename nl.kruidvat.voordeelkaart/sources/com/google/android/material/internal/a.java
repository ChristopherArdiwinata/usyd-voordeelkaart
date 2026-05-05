package com.google.android.material.internal;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.google.android.material.internal.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CheckableGroup.java */
/* JADX INFO: loaded from: classes4.dex */
public class a<T extends l<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Integer, T> f17854a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Integer> f17855b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f17856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f17858e;

    /* JADX INFO: renamed from: com.google.android.material.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CheckableGroup.java */
    class C0257a implements l.a<T> {
        C0257a() {
        }

        @Override // com.google.android.material.internal.l.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(T t11, boolean z11) {
            if (!z11) {
                a aVar = a.this;
                if (!aVar.r(t11, aVar.f17858e)) {
                    return;
                }
            } else if (!a.this.g(t11)) {
                return;
            }
            a.this.m();
        }
    }

    /* JADX INFO: compiled from: CheckableGroup.java */
    public interface b {
        void a(@NonNull Set<Integer> set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(@NonNull l<T> lVar) {
        int id2 = lVar.getId();
        if (this.f17855b.contains(Integer.valueOf(id2))) {
            return false;
        }
        T t11 = this.f17854a.get(Integer.valueOf(k()));
        if (t11 != null) {
            r(t11, false);
        }
        boolean zAdd = this.f17855b.add(Integer.valueOf(id2));
        if (!lVar.isChecked()) {
            lVar.setChecked(true);
        }
        return zAdd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        b bVar = this.f17856c;
        if (bVar != null) {
            bVar.a(i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r(@NonNull l<T> lVar, boolean z11) {
        int id2 = lVar.getId();
        if (!this.f17855b.contains(Integer.valueOf(id2))) {
            return false;
        }
        if (z11 && this.f17855b.size() == 1 && this.f17855b.contains(Integer.valueOf(id2))) {
            lVar.setChecked(true);
            return false;
        }
        boolean zRemove = this.f17855b.remove(Integer.valueOf(id2));
        if (lVar.isChecked()) {
            lVar.setChecked(false);
        }
        return zRemove;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void e(T t11) {
        this.f17854a.put(Integer.valueOf(t11.getId()), t11);
        if (t11.isChecked()) {
            g(t11);
        }
        t11.setInternalOnCheckedChangeListener(new C0257a());
    }

    public void f(int i11) {
        T t11 = this.f17854a.get(Integer.valueOf(i11));
        if (t11 != null && g(t11)) {
            m();
        }
    }

    public void h() {
        boolean zIsEmpty = this.f17855b.isEmpty();
        Iterator<T> it = this.f17854a.values().iterator();
        while (it.hasNext()) {
            r(it.next(), false);
        }
        if (zIsEmpty) {
            return;
        }
        m();
    }

    @NonNull
    public Set<Integer> i() {
        return new HashSet(this.f17855b);
    }

    @NonNull
    public List<Integer> j(@NonNull ViewGroup viewGroup) {
        Set<Integer> setI = i();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof l) && setI.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    public int k() {
        if (!this.f17857d || this.f17855b.isEmpty()) {
            return -1;
        }
        return this.f17855b.iterator().next().intValue();
    }

    public boolean l() {
        return this.f17857d;
    }

    public void n(T t11) {
        t11.setInternalOnCheckedChangeListener(null);
        this.f17854a.remove(Integer.valueOf(t11.getId()));
        this.f17855b.remove(Integer.valueOf(t11.getId()));
    }

    public void o(b bVar) {
        this.f17856c = bVar;
    }

    public void p(boolean z11) {
        this.f17858e = z11;
    }

    public void q(boolean z11) {
        if (this.f17857d != z11) {
            this.f17857d = z11;
            h();
        }
    }
}
