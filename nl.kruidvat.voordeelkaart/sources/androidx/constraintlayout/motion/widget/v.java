package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.motion.widget.u;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.k;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: ViewTransitionController.java */
/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f5708a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashSet<View> f5710c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<u.b> f5712e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<u> f5709b = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f5711d = "ViewTransitionController";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<u.b> f5713f = new ArrayList<>();

    /* JADX INFO: compiled from: ViewTransitionController.java */
    class a implements k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f5714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5715b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f5716c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f5717d;

        a(u uVar, int i11, boolean z11, int i12) {
            this.f5714a = uVar;
            this.f5715b = i11;
            this.f5716c = z11;
            this.f5717d = i12;
        }
    }

    public v(p pVar) {
        this.f5708a = pVar;
    }

    private void e(u uVar, boolean z11) {
        ConstraintLayout.getSharedValues().a(uVar.h(), new a(uVar, uVar.h(), z11, uVar.g()));
    }

    private void i(u uVar, View... viewArr) {
        int currentState = this.f5708a.getCurrentState();
        if (uVar.f5673e == 2) {
            uVar.c(this, this.f5708a, currentState, null, viewArr);
            return;
        }
        if (currentState != -1) {
            androidx.constraintlayout.widget.d dVarU = this.f5708a.U(currentState);
            if (dVarU == null) {
                return;
            }
            uVar.c(this, this.f5708a, currentState, dVarU, viewArr);
            return;
        }
        Log.w(this.f5711d, "No support for ViewTransition within transition yet. Currently: " + this.f5708a.toString());
    }

    public void a(u uVar) {
        this.f5709b.add(uVar);
        this.f5710c = null;
        if (uVar.i() == 4) {
            e(uVar, true);
        } else if (uVar.i() == 5) {
            e(uVar, false);
        }
    }

    void b(u.b bVar) {
        if (this.f5712e == null) {
            this.f5712e = new ArrayList<>();
        }
        this.f5712e.add(bVar);
    }

    void c() {
        ArrayList<u.b> arrayList = this.f5712e;
        if (arrayList == null) {
            return;
        }
        Iterator<u.b> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f5712e.removeAll(this.f5713f);
        this.f5713f.clear();
        if (this.f5712e.isEmpty()) {
            this.f5712e = null;
        }
    }

    void d() {
        this.f5708a.invalidate();
    }

    void f(u.b bVar) {
        this.f5713f.add(bVar);
    }

    void g(MotionEvent motionEvent) {
        int currentState = this.f5708a.getCurrentState();
        if (currentState == -1) {
            return;
        }
        if (this.f5710c == null) {
            this.f5710c = new HashSet<>();
            for (u uVar : this.f5709b) {
                int childCount = this.f5708a.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = this.f5708a.getChildAt(i11);
                    if (uVar.j(childAt)) {
                        childAt.getId();
                        this.f5710c.add(childAt);
                    }
                }
            }
        }
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        Rect rect = new Rect();
        int action = motionEvent.getAction();
        ArrayList<u.b> arrayList = this.f5712e;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<u.b> it = this.f5712e.iterator();
            while (it.hasNext()) {
                it.next().d(action, x11, y11);
            }
        }
        if (action == 0 || action == 1) {
            androidx.constraintlayout.widget.d dVarU = this.f5708a.U(currentState);
            for (u uVar2 : this.f5709b) {
                if (uVar2.l(action)) {
                    for (View view : this.f5710c) {
                        if (uVar2.j(view)) {
                            view.getHitRect(rect);
                            if (rect.contains((int) x11, (int) y11)) {
                                uVar2.c(this, this.f5708a, currentState, dVarU, view);
                            }
                        }
                    }
                }
            }
        }
    }

    void h(int i11, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        u uVar = null;
        for (u uVar2 : this.f5709b) {
            if (uVar2.e() == i11) {
                for (View view : viewArr) {
                    if (uVar2.d(view)) {
                        arrayList.add(view);
                    }
                }
                if (!arrayList.isEmpty()) {
                    i(uVar2, (View[]) arrayList.toArray(new View[0]));
                    arrayList.clear();
                }
                uVar = uVar2;
            }
        }
        if (uVar == null) {
            Log.e(this.f5711d, " Could not find ViewTransition");
        }
    }
}
