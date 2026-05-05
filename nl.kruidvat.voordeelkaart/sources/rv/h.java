package rv;

import com.adyen.threeds2.R;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.f0;
import com.google.protobuf.s1;
import cx.x;
import kotlin.AbstractC2949n;
import kotlin.C2953p;
import kotlin.C2955r;
import kotlin.EvaluateResultValue;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import pv.w;

/* JADX INFO: compiled from: expressions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001/B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\u00132\u0006\u0010\t\u001a\u00020\bH\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010(\u001a\u00020\u00178\u0010X\u0090\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0019R\u001a\u0010.\u001a\u00020)8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u00060"}, d2 = {"Lrv/h;", "Lrv/n;", "Lpv/q;", "fieldPath", "<init>", "(Lpv/q;)V", "Lcx/x;", "fieldValue", "Lsv/r;", "context", "Lsv/n;", "h", "(Lcx/x;Lsv/r;)Lsv/n;", "Lcom/google/firebase/firestore/f0;", "userDataReader", "d", "(Lcom/google/firebase/firestore/f0;)Lcx/x;", "i", "()Lcx/x;", "Lkotlin/Function1;", "Lpv/r;", "c", "(Lsv/r;)Lz30/l;", "", "b", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lpv/q;", "getFieldPath$com_google_firebase_firebase_firestore", "()Lpv/q;", "e", "Ljava/lang/String;", "g", "alias", "Lrv/e;", "f", "Lrv/e;", "getExpr$com_google_firebase_firebase_firestore", "()Lrv/e;", "expr", "a", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h extends n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h f66316h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h f66317i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final h f66318j;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pv.q fieldPath;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String alias;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final e expr;

    /* JADX INFO: compiled from: expressions.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66322a;

        static {
            int[] iArr = new int[com.google.firebase.firestore.f.values().length];
            try {
                iArr[com.google.firebase.firestore.f.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.google.firebase.firestore.f.ESTIMATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.google.firebase.firestore.f.PREVIOUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f66322a = iArr;
        }
    }

    static {
        pv.q KEY_PATH = pv.q.f61964b;
        kotlin.jvm.internal.s.h(KEY_PATH, "KEY_PATH");
        f66316h = new h(KEY_PATH);
        pv.q UPDATE_TIME_PATH = pv.q.f61965c;
        kotlin.jvm.internal.s.h(UPDATE_TIME_PATH, "UPDATE_TIME_PATH");
        f66317i = new h(UPDATE_TIME_PATH);
        pv.q CREATE_TIME_PATH = pv.q.f61966d;
        kotlin.jvm.internal.s.h(CREATE_TIME_PATH, "CREATE_TIME_PATH");
        f66318j = new h(CREATE_TIME_PATH);
    }

    public h(pv.q fieldPath) {
        kotlin.jvm.internal.s.i(fieldPath, "fieldPath");
        this.fieldPath = fieldPath;
        String strC = fieldPath.c();
        kotlin.jvm.internal.s.h(strC, "canonicalString(...)");
        this.alias = strC;
        this.expr = this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2949n f(h hVar, C2955r c2955r, pv.r input) {
        kotlin.jvm.internal.s.i(input, "input");
        pv.q qVar = hVar.fieldPath;
        if (kotlin.jvm.internal.s.e(qVar, pv.q.f61964b)) {
            FirebaseFirestore firestore = c2955r.getPipeline().getFirestore();
            com.google.firebase.firestore.e eVarD = firestore != null ? firestore.d(input.getKey().n().c()) : null;
            kotlin.jvm.internal.s.f(eVarD);
            return new EvaluateResultValue(w.A(eVarD));
        }
        if (kotlin.jvm.internal.s.e(qVar, pv.q.f61966d)) {
            Timestamp timestampB = input.l().b();
            kotlin.jvm.internal.s.h(timestampB, "getTimestamp(...)");
            return new EvaluateResultValue(w.y(timestampB));
        }
        if (kotlin.jvm.internal.s.e(qVar, pv.q.f61965c)) {
            Timestamp timestampB2 = input.getVersion().b();
            kotlin.jvm.internal.s.h(timestampB2, "getTimestamp(...)");
            return new EvaluateResultValue(w.y(timestampB2));
        }
        x xVarD = input.d(hVar.fieldPath);
        if (xVarD != null) {
            AbstractC2949n abstractC2949nH = pv.u.c(xVarD) ? hVar.h(xVarD, c2955r) : new EvaluateResultValue(xVarD);
            if (abstractC2949nH != null) {
                return abstractC2949nH;
            }
        }
        return C2953p.f69938g;
    }

    private final AbstractC2949n h(x fieldValue, C2955r context) {
        context.getPipeline().h();
        int i11 = b.f66322a[com.google.firebase.firestore.f.NONE.ordinal()];
        if (i11 == 1) {
            return AbstractC2949n.INSTANCE.g();
        }
        if (i11 != 2) {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            x xVarB = pv.u.b(fieldValue);
            return xVarB == null ? AbstractC2949n.INSTANCE.g() : new EvaluateResultValue(xVarB);
        }
        AbstractC2949n.Companion companion = AbstractC2949n.INSTANCE;
        s1 s1VarA = pv.u.a(fieldValue);
        kotlin.jvm.internal.s.h(s1VarA, "getLocalWriteTime(...)");
        return companion.n(s1VarA);
    }

    @Override // rv.e
    public String b() {
        return "fld(" + this.fieldPath.c() + ')';
    }

    @Override // rv.e
    public z30.l<pv.r, AbstractC2949n> c(final C2955r context) {
        kotlin.jvm.internal.s.i(context, "context");
        return new z30.l() { // from class: rv.g
            @Override // z30.l
            public final Object invoke(Object obj) {
                return h.f(this.f66313a, context, (pv.r) obj);
            }
        };
    }

    @Override // rv.e
    public x d(f0 userDataReader) {
        kotlin.jvm.internal.s.i(userDataReader, "userDataReader");
        return i();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof h) {
            return kotlin.jvm.internal.s.e(this.fieldPath, ((h) other).fieldPath);
        }
        return false;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public String getAlias() {
        return this.alias;
    }

    public int hashCode() {
        return this.fieldPath.hashCode();
    }

    public final x i() {
        x xVarBuild = x.I0().G(this.fieldPath.c()).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        return xVarBuild;
    }
}
