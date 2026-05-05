package i40;

import com.adyen.threeds2.R;
import g40.g;
import g60.l0;
import j40.l;
import j40.l1;
import j40.y3;
import kotlin.Metadata;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import l30.i;
import o50.j;
import o50.u;
import p40.f1;
import s50.h;

/* JADX INFO: compiled from: reflectLambda.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"R", "Ll30/i;", "Lg40/g;", "a", "(Ll30/i;)Lg40/g;", "kotlin-reflection"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: compiled from: reflectLambda.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends p implements z30.p<l0, j, f1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f36555b = new a();

        a() {
            super(2, l0.class, "loadFunction", "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;", 0);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final f1 invoke(l0 p02, j p12) {
            s.i(p02, "p0");
            s.i(p12, "p1");
            return p02.v(p12);
        }
    }

    public static final <R> g<R> a(i<? extends R> iVar) {
        s.i(iVar, "<this>");
        Metadata metadata = (Metadata) iVar.getClass().getAnnotation(Metadata.class);
        if (metadata == null) {
            return null;
        }
        String[] strArrD1 = metadata.d1();
        if (strArrD1.length == 0) {
            strArrD1 = null;
        }
        if (strArrD1 == null) {
            return null;
        }
        l30.s<s50.e, j> sVarJ = h.j(strArrD1, metadata.d2());
        s50.e eVarA = sVarJ.a();
        j jVarB = sVarJ.b();
        q50.c cVar = new q50.c(metadata.mv(), (metadata.xi() & 8) != 0);
        Class<?> cls = iVar.getClass();
        u uVarB0 = jVarB.B0();
        s.h(uVarB0, "getTypeTable(...)");
        return new l1(l.f41274d, (f1) y3.h(cls, jVarB, eVarA, new q50.h(uVarB0), cVar, a.f36555b));
    }
}
