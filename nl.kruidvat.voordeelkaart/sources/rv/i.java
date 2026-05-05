package rv;

import com.adyen.threeds2.R;
import com.google.firebase.firestore.f0;
import cx.n;
import cx.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.AbstractC2949n;
import kotlin.C2940i0;
import kotlin.C2955r;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: expressions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0017\u0018\u00002\u00020\u0001Bi\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012<\u0010\n\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004j\u0002`\b0\u0005\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004j\u0002`\b0\u0004j\u0002`\t\u0012\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010B)\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0010¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004j\u0002`\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010%\u001a\u0004\b&\u0010\u001cRJ\u0010\n\u001a8\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004j\u0002`\b0\u0005\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004j\u0002`\b0\u0004j\u0002`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010'R\"\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Lrv/i;", "Lrv/e;", "", "name", "Lkotlin/Function1;", "", "Lpv/r;", "Lsv/n;", "Lcom/google/firebase/firestore/pipeline/evaluation/EvaluateDocument;", "Lcom/google/firebase/firestore/pipeline/evaluation/EvaluateFunction;", "function", "", "params", "Lrv/k;", "options", "<init>", "(Ljava/lang/String;Lz30/l;[Lrv/e;Lrv/k;)V", "(Ljava/lang/String;Ljava/util/List;Lrv/k;)V", "Lcom/google/firebase/firestore/f0;", "userDataReader", "Lcx/x;", "d", "(Lcom/google/firebase/firestore/f0;)Lcx/x;", "Lsv/r;", "context", "c", "(Lsv/r;)Lz30/l;", "b", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/lang/String;", "getName$com_google_firebase_firebase_firestore", "Lz30/l;", "e", "[Lrv/e;", "getParams$com_google_firebase_firebase_firestore", "()[Lrv/e;", "f", "Lrv/k;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class i extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final z30.l<List<? extends z30.l<? super pv.r, ? extends AbstractC2949n>>, z30.l<pv.r, AbstractC2949n>> function;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final e[] params;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final k options;

    /* JADX INFO: compiled from: expressions.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class a extends kotlin.jvm.internal.a implements z30.p<String, x, j0> {
        a(Object obj) {
            super(2, obj, n.b.class, "putOptions", "putOptions(Ljava/lang/String;Lcom/google/firestore/v1/Value;)Lcom/google/firestore/v1/Function$Builder;", 8);
        }

        public final void a(String str, x xVar) {
            ((n.b) this.f45098a).C(str, xVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(String str, x xVar) {
            a(str, xVar);
            return j0.f45804a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(String name, z30.l<? super List<? extends z30.l<? super pv.r, ? extends AbstractC2949n>>, ? extends z30.l<? super pv.r, ? extends AbstractC2949n>> function, e[] params, k options) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(function, "function");
        kotlin.jvm.internal.s.i(params, "params");
        kotlin.jvm.internal.s.i(options, "options");
        this.name = name;
        this.function = function;
        this.params = params;
        this.options = options;
    }

    @Override // rv.e
    public String b() {
        e[] eVarArr = this.params;
        ArrayList arrayList = new ArrayList(eVarArr.length);
        for (e eVar : eVarArr) {
            arrayList.add(eVar.b());
        }
        return "fn(" + this.name + '[' + kotlin.collections.u.C0(arrayList, ",", null, null, 0, null, null, 62, null) + "])";
    }

    @Override // rv.e
    public final z30.l<pv.r, AbstractC2949n> c(C2955r context) {
        kotlin.jvm.internal.s.i(context, "context");
        z30.l<List<? extends z30.l<? super pv.r, ? extends AbstractC2949n>>, z30.l<pv.r, AbstractC2949n>> lVar = this.function;
        e[] eVarArr = this.params;
        ArrayList arrayList = new ArrayList(eVarArr.length);
        for (e eVar : eVarArr) {
            arrayList.add(eVar.c(context));
        }
        return lVar.invoke(arrayList);
    }

    @Override // rv.e
    public x d(f0 userDataReader) {
        kotlin.jvm.internal.s.i(userDataReader, "userDataReader");
        n.b bVarK0 = cx.n.k0();
        bVarK0.D(this.name);
        for (e eVar : this.params) {
            bVarK0.B(eVar.d(userDataReader));
        }
        this.options.a(new a(bVarK0));
        x xVarBuild = x.I0().H(bVarK0).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        return xVarBuild;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof i)) {
            return false;
        }
        i iVar = (i) other;
        return kotlin.jvm.internal.s.e(this.name, iVar.name) && Arrays.equals(this.params, iVar.params) && kotlin.jvm.internal.s.e(this.options, iVar.options);
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + Arrays.hashCode(this.params)) * 31) + this.options.hashCode();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(String name, List<? extends e> params, k options) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(params, "params");
        kotlin.jvm.internal.s.i(options, "options");
        z30.l<List<? extends z30.l<? super pv.r, ? extends AbstractC2949n>>, z30.l<pv.r, AbstractC2949n>> lVar = j.f66327a.a().get(name);
        this(name, lVar == null ? C2940i0.a() : lVar, (e[]) params.toArray(new e[0]), options);
    }
}
