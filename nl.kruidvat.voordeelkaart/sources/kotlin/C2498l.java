package kotlin;

import androidx.compose.ui.platform.a2;
import androidx.compose.ui.platform.b2;
import androidx.compose.ui.platform.y1;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import kotlin.InterfaceC2432p1;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l30.j0;
import l6.e;
import o4.m;
import z30.l;

/* JADX INFO: renamed from: o6.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002'(B\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\u00060\u0007R\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J/\u0010\u0011\u001a\u00020\f*\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0015\u001a\u00020\u00138\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u0014\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001b\u001a\b\u0018\u00010\u0007R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR$\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u00040\"j\b\u0012\u0004\u0012\u00020\u0004`#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lo6/l;", "Lo6/i;", "<init>", "()V", "Lo6/f;", "f", "()Lo6/f;", "Lo6/l$b;", "g", "()Lo6/l$b;", "Ll30/j0;", "d", "Lo4/m;", "ref", "Lkotlin/Function1;", "Lo6/e;", "constrainBlock", "e", "(Lo4/m;Lo6/f;Lz30/l;)Lo4/m;", "", "Z", "isAnimateChanges", "()Z", "setAnimateChanges", "(Z)V", "isAnimateChanges$annotations", "Lo6/l$b;", "referencesObject", "", "h", "I", "ChildrenStartIndex", "i", "childId", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "j", "Ljava/util/ArrayList;", "childrenRefs", "a", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2498l extends AbstractC2495i {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isAnimateChanges;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private b referencesObject;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final int ChildrenStartIndex;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int childId;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<C2491f> childrenRefs;

    /* JADX INFO: renamed from: o6.l$a */
    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lo6/l$a;", "Ll5/p1;", "Landroidx/compose/ui/platform/b2;", "Lo6/f;", "ref", "Lkotlin/Function1;", "Lo6/e;", "Ll30/j0;", "constrainBlock", "<init>", "(Lo6/f;Lz30/l;)V", "Ll6/e;", "", "parentData", "Lo6/k;", "a", "(Ll6/e;Ljava/lang/Object;)Lo6/k;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Lo6/f;", "f", "Lz30/l;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a extends b2 implements InterfaceC2432p1 {

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final C2491f ref;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final l<C2489e, j0> constrainBlock;

        /* JADX INFO: renamed from: o6.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: InspectableValue.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {1, 8, 0})
        public static final class C0880a extends u implements l<a2, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2491f f56768b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l f56769c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0880a(C2491f c2491f, l lVar) {
                super(1);
                this.f56768b = c2491f;
                this.f56769c = lVar;
            }

            public final void a(a2 a2Var) {
                a2Var.b("constrainAs");
                a2Var.getProperties().b("ref", this.f56768b);
                a2Var.getProperties().b("constrainBlock", this.f56769c);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(a2 a2Var) {
                a(a2Var);
                return j0.f45804a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(C2491f c2491f, l<? super C2489e, j0> lVar) {
            super(y1.b() ? new C0880a(c2491f, lVar) : y1.a());
            this.ref = c2491f;
            this.constrainBlock = lVar;
        }

        @Override // kotlin.InterfaceC2432p1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C2497k u(e eVar, Object obj) {
            return new C2497k(this.ref, this.constrainBlock);
        }

        public boolean equals(Object other) {
            l<C2489e, j0> lVar = this.constrainBlock;
            a aVar = other instanceof a ? (a) other : null;
            return lVar == (aVar != null ? aVar.constrainBlock : null);
        }

        public int hashCode() {
            return this.constrainBlock.hashCode();
        }
    }

    /* JADX INFO: renamed from: o6.l$b */
    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0004\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0010\u0010\t\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\u0006J\u0010\u0010\n\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u0010\u0010\f\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0010\u0010\r\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, d2 = {"Lo6/l$b;", "", "<init>", "(Lo6/l;)V", "Lo6/f;", "a", "()Lo6/f;", "b", "c", "d", "e", "f", "g", "h", "i", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class b {
        public b() {
        }

        public final C2491f a() {
            return C2498l.this.f();
        }

        public final C2491f b() {
            return C2498l.this.f();
        }

        public final C2491f c() {
            return C2498l.this.f();
        }

        public final C2491f d() {
            return C2498l.this.f();
        }

        public final C2491f e() {
            return C2498l.this.f();
        }

        public final C2491f f() {
            return C2498l.this.f();
        }

        public final C2491f g() {
            return C2498l.this.f();
        }

        public final C2491f h() {
            return C2498l.this.f();
        }

        public final C2491f i() {
            return C2498l.this.f();
        }
    }

    public C2498l() {
        super(null);
        this.childId = this.ChildrenStartIndex;
        this.childrenRefs = new ArrayList<>();
    }

    @Override // kotlin.AbstractC2495i
    public void d() {
        super.d();
        this.childId = this.ChildrenStartIndex;
    }

    public final m e(m mVar, C2491f c2491f, l<? super C2489e, j0> lVar) {
        if (this.isAnimateChanges) {
            lVar.invoke(new C2489e(c2491f.getId(), b(c2491f)));
        }
        return mVar.x(new a(c2491f, lVar));
    }

    public final C2491f f() {
        ArrayList<C2491f> arrayList = this.childrenRefs;
        int i11 = this.childId;
        this.childId = i11 + 1;
        C2491f c2491f = (C2491f) kotlin.collections.u.v0(arrayList, i11);
        if (c2491f != null) {
            return c2491f;
        }
        C2491f c2491f2 = new C2491f(Integer.valueOf(this.childId));
        this.childrenRefs.add(c2491f2);
        return c2491f2;
    }

    public final b g() {
        b bVar = this.referencesObject;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.referencesObject = bVar2;
        return bVar2;
    }
}
