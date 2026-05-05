package u70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.jvm.internal.s;
import l30.j0;
import u70.m;
import w70.n2;
import x60.r;

/* JADX INFO: compiled from: SerialDescriptors.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\r\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001aI\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000f2\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u00032\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"", "serialName", "", "Lu70/f;", "typeParameters", "Lkotlin/Function1;", "Lu70/a;", "Ll30/j0;", "builderAction", "c", "(Ljava/lang/String;[Lu70/f;Lz30/l;)Lu70/f;", "Lu70/e;", "kind", "b", "(Ljava/lang/String;Lu70/e;)Lu70/f;", "Lu70/l;", "builder", "d", "(Ljava/lang/String;Lu70/l;[Lu70/f;Lz30/l;)Lu70/f;", "kotlinx-serialization-core"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {
    public static final f b(String serialName, e kind) {
        s.i(serialName, "serialName");
        s.i(kind, "kind");
        if (r.q0(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        return n2.a(serialName, kind);
    }

    public static final f c(String serialName, f[] typeParameters, z30.l<? super a, j0> builderAction) {
        s.i(serialName, "serialName");
        s.i(typeParameters, "typeParameters");
        s.i(builderAction, "builderAction");
        if (r.q0(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        a aVar = new a(serialName);
        builderAction.invoke(aVar);
        return new h(serialName, m.a.f75372a, aVar.f().size(), n.i1(typeParameters), aVar);
    }

    public static final f d(String serialName, l kind, f[] typeParameters, z30.l<? super a, j0> builder) {
        s.i(serialName, "serialName");
        s.i(kind, "kind");
        s.i(typeParameters, "typeParameters");
        s.i(builder, "builder");
        if (r.q0(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (s.e(kind, m.a.f75372a)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        a aVar = new a(serialName);
        builder.invoke(aVar);
        return new h(serialName, kind, aVar.f().size(), n.i1(typeParameters), aVar);
    }

    public static /* synthetic */ f e(String str, l lVar, f[] fVarArr, z30.l lVar2, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            lVar2 = new z30.l() { // from class: u70.j
                @Override // z30.l
                public final Object invoke(Object obj2) {
                    return k.f((a) obj2);
                }
            };
        }
        return d(str, lVar, fVarArr, lVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(a aVar) {
        s.i(aVar, "<this>");
        return j0.f45804a;
    }
}
