package rv;

import com.adyen.threeds2.R;
import com.google.firebase.firestore.f0;
import cx.r;
import cx.x;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import rv.r;

/* JADX INFO: compiled from: stage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0019\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0003H ¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\n\u001a\u00020\tH ¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\u0082\u0001\u0006\u0019\u001a\u001b\u001c\u001d\u001e¨\u0006\u001f"}, d2 = {"Lrv/r;", "T", "", "", "name", "Lrv/k;", "options", "<init>", "(Ljava/lang/String;Lrv/k;)V", "Lcom/google/firebase/firestore/f0;", "userDataReader", "Lcx/r$c;", "e", "(Lcom/google/firebase/firestore/f0;)Lcx/r$c;", "b", "()Ljava/lang/String;", "Lw60/h;", "Lcx/x;", "a", "(Lcom/google/firebase/firestore/f0;)Lw60/h;", "Ljava/lang/String;", "c", "Lrv/k;", "d", "()Lrv/k;", "Lrv/a;", "Lrv/b;", "Lrv/d;", "Lrv/l;", "Lrv/q;", "Lrv/u;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class r<T extends r<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k options;

    /* JADX INFO: compiled from: stage.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class a extends kotlin.jvm.internal.a implements z30.p<String, x, j0> {
        a(Object obj) {
            super(2, obj, r.c.a.class, "putOptions", "putOptions(Ljava/lang/String;Lcom/google/firestore/v1/Value;)Lcom/google/firestore/v1/Pipeline$Stage$Builder;", 8);
        }

        public final void a(String str, x xVar) {
            ((r.c.a) this.f45098a).C(str, xVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(String str, x xVar) {
            a(str, xVar);
            return j0.f45804a;
        }
    }

    public /* synthetic */ r(String str, k kVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, kVar);
    }

    public abstract w60.h<x> a(f0 userDataReader);

    public abstract String b();

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final k getOptions() {
        return this.options;
    }

    public final r.c e(f0 userDataReader) {
        kotlin.jvm.internal.s.i(userDataReader, "userDataReader");
        r.c.a aVarJ0 = r.c.j0();
        aVarJ0.D(this.name);
        Iterator<x> it = a(userDataReader).iterator();
        while (it.hasNext()) {
            aVarJ0.B(it.next());
        }
        this.options.a(new a(aVarJ0));
        r.c cVarBuild = aVarJ0.build();
        kotlin.jvm.internal.s.h(cVarBuild, "build(...)");
        return cVarBuild;
    }

    private r(String str, k kVar) {
        this.name = str;
        this.options = kVar;
    }
}
