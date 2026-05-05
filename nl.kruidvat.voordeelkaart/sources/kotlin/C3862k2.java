package kotlin;

import b4.b;
import com.adyen.threeds2.R;
import f2.a1;
import f2.q0;
import f2.t0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import z30.l;

/* JADX INFO: renamed from: z3.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Recomposer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003J\u001f\u0010\r\u001a\u0004\u0018\u00010\u00062\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0010\u001a\u00020\u000f2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u0019\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004\u0012\u0004\u0012\u00020\u00060\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R(\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00040\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u001b"}, d2 = {"Lz3/k2;", "", "<init>", "()V", "Lz3/b2;", "content", "Lz3/l2;", "nestedContent", "Ll30/j0;", "b", "(Lz3/b2;Lz3/l2;)V", "c", "key", "e", "(Lz3/b2;)Lz3/l2;", "", "d", "(Lz3/b2;)Z", "Lz3/e2;", "reference", "f", "(Lz3/e2;)V", "Lb4/b;", "a", "Lf2/t0;", "contentMap", "containerMap", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3862k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, Object> contentMap = b.e(null, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, Object> containerMap = b.e(null, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(C3820e2 c3820e2, C3869l2 c3869l2) {
        return s.e(c3869l2.getContainer(), c3820e2);
    }

    public final void b(C3799b2<Object> content, C3869l2 nestedContent) {
        b.a(this.contentMap, content, nestedContent);
        b.a(this.containerMap, nestedContent.getContainer(), content);
    }

    public final void c() {
        b.c(this.contentMap);
        b.c(this.containerMap);
    }

    public final boolean d(C3799b2<Object> key) {
        return b.f(this.contentMap, key);
    }

    public final C3869l2 e(C3799b2<Object> key) {
        C3869l2 c3869l2 = (C3869l2) b.m(this.contentMap, key);
        if (b.j(this.contentMap)) {
            b.c(this.containerMap);
        }
        return c3869l2;
    }

    public final void f(final C3820e2 reference) {
        Object objE = this.containerMap.e(reference);
        if (objE != null) {
            if (!(objE instanceof q0)) {
                s.g(objE, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                b.n(this.contentMap, (C3799b2) objE, new l() { // from class: z3.j2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C3862k2.g(reference, (C3869l2) obj));
                    }
                });
                return;
            }
            a1 a1Var = (a1) objE;
            Object[] objArr = a1Var.content;
            int i11 = a1Var._size;
            for (int i12 = 0; i12 < i11; i12++) {
                Object obj = objArr[i12];
                s.g(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                b.n(this.contentMap, (C3799b2) obj, new l() { // from class: z3.j2
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(C3862k2.g(reference, (C3869l2) obj2));
                    }
                });
            }
        }
    }
}
