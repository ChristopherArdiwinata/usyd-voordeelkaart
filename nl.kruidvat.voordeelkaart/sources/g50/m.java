package g50;

import h50.b1;
import java.util.Map;
import k50.y;
import k50.z;
import kotlin.jvm.internal.s;
import p40.l1;

/* JADX INFO: compiled from: resolvers.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f31301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p40.m f31302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f31303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<y, Integer> f31304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j60.h<y, b1> f31305e;

    public m(k c11, p40.m containingDeclaration, z typeParameterOwner, int i11) {
        s.i(c11, "c");
        s.i(containingDeclaration, "containingDeclaration");
        s.i(typeParameterOwner, "typeParameterOwner");
        this.f31301a = c11;
        this.f31302b = containingDeclaration;
        this.f31303c = i11;
        this.f31304d = u60.a.d(typeParameterOwner.getTypeParameters());
        this.f31305e = c11.e().i(new l(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b1 c(m mVar, y typeParameter) {
        s.i(typeParameter, "typeParameter");
        Integer num = mVar.f31304d.get(typeParameter);
        if (num == null) {
            return null;
        }
        return new b1(c.k(c.c(mVar.f31301a, mVar), mVar.f31302b.getAnnotations()), typeParameter, mVar.f31303c + num.intValue(), mVar.f31302b);
    }

    @Override // g50.p
    public l1 a(y javaTypeParameter) {
        s.i(javaTypeParameter, "javaTypeParameter");
        b1 b1VarInvoke = this.f31305e.invoke(javaTypeParameter);
        return b1VarInvoke != null ? b1VarInvoke : this.f31301a.f().a(javaTypeParameter);
    }
}
