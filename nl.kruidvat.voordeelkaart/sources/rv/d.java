package rv;

import com.adyen.threeds2.R;
import com.google.firebase.firestore.f0;
import cx.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import kotlin.Metadata;
import pv.w;

/* JADX INFO: compiled from: stage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR+\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\t0\u001ej\b\u0012\u0004\u0012\u00020\t`\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lrv/d;", "Lrv/r;", "", "Lpv/t;", "documents", "Lrv/k;", "options", "<init>", "([Lpv/t;Lrv/k;)V", "", "b", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lcom/google/firebase/firestore/f0;", "userDataReader", "Lw60/h;", "Lcx/x;", "a", "(Lcom/google/firebase/firestore/f0;)Lw60/h;", "c", "[Lpv/t;", "h", "()[Lpv/t;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "d", "Ll30/m;", "getDocKeySet", "()Ljava/util/HashSet;", "docKeySet", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d extends r<d> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pv.t[] documents;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l30.m docKeySet;

    /* JADX INFO: compiled from: stage.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.l<pv.t, x> {
        a(Object obj) {
            super(1, obj, w.class, "encodeValue", "encodeValue(Lcom/google/firebase/firestore/model/ResourcePath;)Lcom/google/firestore/v1/Value;", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final x invoke(pv.t p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            return w.J(p02);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(pv.t[] documents, k options) {
        super("documents", options, null);
        kotlin.jvm.internal.s.i(documents, "documents");
        kotlin.jvm.internal.s.i(options, "options");
        this.documents = documents;
        this.docKeySet = l30.n.b(new z30.a() { // from class: rv.c
            @Override // z30.a
            public final Object invoke() {
                return d.g(this.f66306a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashSet g(d dVar) {
        pv.t[] tVarArr = dVar.documents;
        ArrayList arrayList = new ArrayList(tVarArr.length);
        for (pv.t tVar : tVarArr) {
            arrayList.add(tVar.c());
        }
        return kotlin.collections.u.i1(arrayList);
    }

    @Override // rv.r
    public w60.h<x> a(f0 userDataReader) {
        kotlin.jvm.internal.s.i(userDataReader, "userDataReader");
        return w60.k.R(kotlin.collections.n.Y(this.documents), new a(w.f61982a));
    }

    @Override // rv.r
    public String b() {
        return getName() + '(' + kotlin.collections.u.C0(kotlin.collections.n.V0(this.documents), ",", null, null, 0, null, null, 62, null) + ')';
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof d)) {
            return false;
        }
        d dVar = (d) other;
        return Arrays.equals(this.documents, dVar.documents) && kotlin.jvm.internal.s.e(getOptions(), dVar.getOptions());
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final pv.t[] getDocuments() {
        return this.documents;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.documents) * 31) + getOptions().hashCode();
    }
}
