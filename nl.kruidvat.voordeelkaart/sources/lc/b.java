package lc;

import com.adyen.threeds2.R;
import f70.b2;
import kotlin.Metadata;

/* JADX INFO: compiled from: RequestDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, d2 = {"Llc/b;", "Llc/n;", "Lf70/b2;", "job", "e", "(Lf70/b2;)Lf70/b2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lf70/b2;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@y30.b
public final class b implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b2 job;

    private /* synthetic */ b(b2 b2Var) {
        this.job = b2Var;
    }

    public static final /* synthetic */ b d(b2 b2Var) {
        return new b(b2Var);
    }

    public static boolean f(b2 b2Var, Object obj) {
        return (obj instanceof b) && kotlin.jvm.internal.s.e(b2Var, ((b) obj).getJob());
    }

    public static int g(b2 b2Var) {
        return b2Var.hashCode();
    }

    public static String h(b2 b2Var) {
        return "BaseRequestDelegate(job=" + b2Var + ')';
    }

    public boolean equals(Object other) {
        return f(this.job, other);
    }

    public int hashCode() {
        return g(this.job);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final /* synthetic */ b2 getJob() {
        return this.job;
    }

    public String toString() {
        return h(this.job);
    }

    public static b2 e(b2 b2Var) {
        return b2Var;
    }
}
