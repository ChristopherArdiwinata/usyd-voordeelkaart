package kotlin;

import b4.c;
import com.adyen.threeds2.R;
import f40.k;
import f70.n;
import java.util.concurrent.CancellationException;
import kotlin.C2514a0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.u;
import s2.e;
import u4.g;
import z30.l;

/* JADX INFO: renamed from: p2.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BringIntoViewRequestPriorityQueue.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lp2/w;", "", "<init>", "()V", "Lp2/a0$a;", "request", "", "d", "(Lp2/a0$a;)Z", "Ll30/j0;", "f", "", "cause", "c", "(Ljava/lang/Throwable;)V", "Lb4/c;", "a", "Lb4/c;", "requests", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2612w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f60057b = c.f9620d;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c<C2514a0.a> requests = new c<>(new C2514a0.a[16], 0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(C2612w c2612w, C2514a0.a aVar, Throwable th2) {
        c2612w.requests.p(aVar);
        return j0.f45804a;
    }

    public final void c(Throwable cause) {
        c<C2514a0.a> cVar = this.requests;
        int size = cVar.getSize();
        n[] nVarArr = new n[size];
        for (int i11 = 0; i11 < size; i11++) {
            nVarArr[i11] = cVar.content[i11].a();
        }
        for (int i12 = 0; i12 < size; i12++) {
            nVarArr[i12].G(cause);
        }
        if (this.requests.getSize() == 0) {
            return;
        }
        e.c("uncancelled requests present");
    }

    public final boolean d(final C2514a0.a request) {
        g gVarInvoke = request.b().invoke();
        if (gVarInvoke == null) {
            n<j0> nVarA = request.a();
            u.Companion companion = u.INSTANCE;
            nVarA.resumeWith(u.b(j0.f45804a));
            return false;
        }
        request.a().v(new l() { // from class: p2.v
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C2612w.e(this.f60053a, request, (Throwable) obj);
            }
        });
        f40.g gVarW = k.w(0, this.requests.getSize());
        int first = gVarW.getFirst();
        int last = gVarW.getLast();
        if (first <= last) {
            while (true) {
                g gVarInvoke2 = this.requests.content[last].b().invoke();
                if (gVarInvoke2 != null) {
                    g gVarN = gVarInvoke.n(gVarInvoke2);
                    if (s.e(gVarN, gVarInvoke)) {
                        this.requests.a(last + 1, request);
                        return true;
                    }
                    if (!s.e(gVarN, gVarInvoke2)) {
                        CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                        int size = this.requests.getSize() - 1;
                        if (size <= last) {
                            while (true) {
                                this.requests.content[last].a().G(cancellationException);
                                if (size == last) {
                                    break;
                                }
                                size++;
                            }
                        }
                    }
                }
                if (last == first) {
                    break;
                }
                last--;
            }
        }
        this.requests.a(0, request);
        return true;
    }

    public final void f() {
        f40.g gVarW = k.w(0, this.requests.getSize());
        int first = gVarW.getFirst();
        int last = gVarW.getLast();
        if (first <= last) {
            while (true) {
                this.requests.content[first].a().resumeWith(u.b(j0.f45804a));
                if (first == last) {
                    break;
                } else {
                    first++;
                }
            }
        }
        this.requests.h();
    }
}
