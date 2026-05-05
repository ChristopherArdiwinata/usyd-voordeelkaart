package rv;

import com.adyen.threeds2.R;
import com.google.firebase.firestore.f0;
import cx.x;
import kotlin.AbstractC2949n;
import kotlin.C2955r;
import kotlin.EvaluateResultValue;
import kotlin.Metadata;
import pv.w;
import rv.e;

/* JADX INFO: compiled from: expressions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \b2\u00020\u0001:\u0002\u0005\bB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH ¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011j\u0002`\u00142\u0006\u0010\u0010\u001a\u00020\u000fH ¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lrv/e;", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", "Lrv/m;", "a", "()Lrv/m;", "Lcom/google/firebase/firestore/f0;", "userDataReader", "Lcx/x;", "d", "(Lcom/google/firebase/firestore/f0;)Lcx/x;", "Lsv/r;", "context", "Lkotlin/Function1;", "Lpv/r;", "Lsv/n;", "Lcom/google/firebase/firestore/pipeline/evaluation/EvaluateDocument;", "c", "(Lsv/r;)Lz30/l;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e f66310b = new b(w.NULL_VALUE);

    /* JADX INFO: compiled from: expressions.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lrv/e$b;", "Lrv/e;", "Lcx/x;", "value", "<init>", "(Lcx/x;)V", "Lcom/google/firebase/firestore/f0;", "userDataReader", "d", "(Lcom/google/firebase/firestore/f0;)Lcx/x;", "Lsv/r;", "context", "Lkotlin/Function1;", "Lpv/r;", "Lsv/q;", "c", "(Lsv/r;)Lz30/l;", "", "toString", "()Ljava/lang/String;", "b", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lcx/x;", "getValue", "()Lcx/x;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final x value;

        public b(x value) {
            kotlin.jvm.internal.s.i(value, "value");
            this.value = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final EvaluateResultValue f(b bVar, pv.r rVar) {
            kotlin.jvm.internal.s.i(rVar, "<unused var>");
            return new EvaluateResultValue(bVar.value);
        }

        @Override // rv.e
        public String b() {
            return "cst(" + w.c(this.value) + ')';
        }

        @Override // rv.e
        public z30.l<pv.r, EvaluateResultValue> c(C2955r context) {
            kotlin.jvm.internal.s.i(context, "context");
            return new z30.l() { // from class: rv.f
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return e.b.f(this.f66312a, (pv.r) obj);
                }
            };
        }

        @Override // rv.e
        public x d(f0 userDataReader) {
            kotlin.jvm.internal.s.i(userDataReader, "userDataReader");
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof b) {
                return kotlin.jvm.internal.s.e(this.value, ((b) other).value);
            }
            return false;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return b();
        }
    }

    public final m a() {
        return m.INSTANCE.a(this);
    }

    public abstract String b();

    public abstract z30.l<pv.r, AbstractC2949n> c(C2955r context);

    public abstract x d(f0 userDataReader);
}
