package y70;

import com.adyen.threeds2.R;
import java.util.Arrays;
import kotlin.Metadata;
import u70.m;

/* JADX INFO: compiled from: JsonPath.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u001e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001d¨\u0006\u001f"}, d2 = {"Ly70/z;", "", "<init>", "()V", "Ll30/j0;", "e", "Lu70/f;", "sd", "c", "(Lu70/f;)V", "", "index", "g", "(I)V", "key", "f", "(Ljava/lang/Object;)V", "d", "b", "", "a", "()Ljava/lang/String;", "toString", "", "[Ljava/lang/Object;", "currentObjectPath", "", "[I", "indicies", "I", "currentDepth", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Object[] currentObjectPath = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int[] indicies;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int currentDepth;

    /* JADX INFO: compiled from: JsonPath.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ly70/z$a;", "", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f90202a = new a();

        private a() {
        }
    }

    public z() {
        int[] iArr = new int[8];
        for (int i11 = 0; i11 < 8; i11++) {
            iArr[i11] = -1;
        }
        this.indicies = iArr;
        this.currentDepth = -1;
    }

    private final void e() {
        int i11 = this.currentDepth * 2;
        Object[] objArrCopyOf = Arrays.copyOf(this.currentObjectPath, i11);
        kotlin.jvm.internal.s.h(objArrCopyOf, "copyOf(...)");
        this.currentObjectPath = objArrCopyOf;
        int[] iArr = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr[i12] = -1;
        }
        kotlin.collections.n.q(this.indicies, iArr, 0, 0, 0, 14, null);
        this.indicies = iArr;
    }

    public final String a() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("$");
        int i11 = this.currentDepth + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            Object obj = this.currentObjectPath[i12];
            if (obj instanceof u70.f) {
                u70.f fVar = (u70.f) obj;
                if (!kotlin.jvm.internal.s.e(fVar.getKind(), m.b.f75373a)) {
                    int i13 = this.indicies[i12];
                    if (i13 >= 0) {
                        sb2.append(".");
                        sb2.append(fVar.e(i13));
                    }
                } else if (this.indicies[i12] != -1) {
                    sb2.append("[");
                    sb2.append(this.indicies[i12]);
                    sb2.append("]");
                }
            } else if (obj != a.f90202a) {
                sb2.append("[");
                sb2.append("'");
                sb2.append(obj);
                sb2.append("'");
                sb2.append("]");
            }
        }
        return sb2.toString();
    }

    public final void b() {
        int i11 = this.currentDepth;
        int[] iArr = this.indicies;
        if (iArr[i11] == -2) {
            iArr[i11] = -1;
            this.currentDepth = i11 - 1;
        }
        int i12 = this.currentDepth;
        if (i12 != -1) {
            this.currentDepth = i12 - 1;
        }
    }

    public final void c(u70.f sd2) {
        kotlin.jvm.internal.s.i(sd2, "sd");
        int i11 = this.currentDepth + 1;
        this.currentDepth = i11;
        if (i11 == this.currentObjectPath.length) {
            e();
        }
        this.currentObjectPath[i11] = sd2;
    }

    public final void d() {
        int[] iArr = this.indicies;
        int i11 = this.currentDepth;
        if (iArr[i11] == -2) {
            this.currentObjectPath[i11] = a.f90202a;
        }
    }

    public final void f(Object key) {
        int[] iArr = this.indicies;
        int i11 = this.currentDepth;
        if (iArr[i11] != -2) {
            int i12 = i11 + 1;
            this.currentDepth = i12;
            if (i12 == this.currentObjectPath.length) {
                e();
            }
        }
        Object[] objArr = this.currentObjectPath;
        int i13 = this.currentDepth;
        objArr[i13] = key;
        this.indicies[i13] = -2;
    }

    public final void g(int index) {
        this.indicies[this.currentDepth] = index;
    }

    public String toString() {
        return a();
    }
}
