package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* JADX INFO: compiled from: BaseMenuPresenter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f3004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Context f3005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f3006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected LayoutInflater f3007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected LayoutInflater f3008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j.a f3009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected k f3012i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3013j;

    public a(Context context, int i11, int i12) {
        this.f3004a = context;
        this.f3007d = LayoutInflater.from(context);
        this.f3010g = i11;
        this.f3011h = i12;
    }

    protected void a(View view, int i11) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f3012i).addView(view, i11);
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(e eVar, boolean z11) {
        j.a aVar = this.f3009f;
        if (aVar != null) {
            aVar.b(eVar, z11);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean c(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void d(j.a aVar) {
        this.f3009f = aVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.j
    public boolean e(m mVar) {
        j.a aVar = this.f3009f;
        e eVar = mVar;
        if (aVar == null) {
            return false;
        }
        if (mVar == null) {
            eVar = this.f3006c;
        }
        return aVar.c(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.j
    public void f(boolean z11) {
        ViewGroup viewGroup = (ViewGroup) this.f3012i;
        if (viewGroup == null) {
            return;
        }
        e eVar = this.f3006c;
        int i11 = 0;
        if (eVar != null) {
            eVar.r();
            ArrayList<g> arrayListE = this.f3006c.E();
            int size = arrayListE.size();
            int i12 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                g gVar = arrayListE.get(i13);
                if (q(i12, gVar)) {
                    View childAt = viewGroup.getChildAt(i12);
                    g itemData = childAt instanceof k.a ? ((k.a) childAt).getItemData() : null;
                    View viewN = n(gVar, childAt, viewGroup);
                    if (gVar != itemData) {
                        viewN.setPressed(false);
                        viewN.jumpDrawablesToCurrentState();
                    }
                    if (viewN != childAt) {
                        a(viewN, i12);
                    }
                    i12++;
                }
            }
            i11 = i12;
        }
        while (i11 < viewGroup.getChildCount()) {
            if (!l(viewGroup, i11)) {
                i11++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean h(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(Context context, e eVar) {
        this.f3005b = context;
        this.f3008e = LayoutInflater.from(context);
        this.f3006c = eVar;
    }

    public abstract void j(g gVar, k.a aVar);

    public k.a k(ViewGroup viewGroup) {
        return (k.a) this.f3007d.inflate(this.f3011h, viewGroup, false);
    }

    protected boolean l(ViewGroup viewGroup, int i11) {
        viewGroup.removeViewAt(i11);
        return true;
    }

    public j.a m() {
        return this.f3009f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View n(g gVar, View view, ViewGroup viewGroup) {
        k.a aVarK = view instanceof k.a ? (k.a) view : k(viewGroup);
        j(gVar, aVarK);
        return (View) aVarK;
    }

    public k o(ViewGroup viewGroup) {
        if (this.f3012i == null) {
            k kVar = (k) this.f3007d.inflate(this.f3010g, viewGroup, false);
            this.f3012i = kVar;
            kVar.a(this.f3006c);
            f(true);
        }
        return this.f3012i;
    }

    public void p(int i11) {
        this.f3013j = i11;
    }

    public abstract boolean q(int i11, g gVar);
}
