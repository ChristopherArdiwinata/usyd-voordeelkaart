package com.google.firebase.firestore;

import com.adyen.threeds2.R;
import cx.r;
import cx.t;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.C2955r;
import kotlin.Metadata;
import nv.h;

/* JADX INFO: compiled from: RealtimePipeline.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0000\u0018\u00002\u00020\u0001BA\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u0012\u0012\u0004\u0012\u00020!0 j\b\u0012\u0004\u0012\u00020!`\"H\u0000¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b&\u0010'R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u00100\u001a\u0004\b1\u00102R$\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R%\u00109\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b#\u00107\u001a\u0004\b8\u00106R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010:\u001a\u0004\b;\u0010<¨\u0006="}, d2 = {"Lcom/google/firebase/firestore/a0;", "", "Lcom/google/firebase/firestore/FirebaseFirestore;", "firestore", "Lcom/google/firebase/firestore/remote/x;", "serializer", "Lcom/google/firebase/firestore/f0;", "userDataReader", "", "Lrv/r;", "stages", "Lnv/h$a;", "internalOptions", "<init>", "(Lcom/google/firebase/firestore/FirebaseFirestore;Lcom/google/firebase/firestore/remote/x;Lcom/google/firebase/firestore/f0;Ljava/util/List;Lnv/h$a;)V", "Lsv/r;", "f", "()Lsv/r;", "Lrv/q;", "i", "()Lrv/q;", "", "c", "()Ljava/lang/String;", "toString", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/util/Comparator;", "Lpv/h;", "Lkotlin/Comparator;", "e", "()Ljava/util/Comparator;", "Lcx/t;", "m", "()Lcx/t;", "a", "Lcom/google/firebase/firestore/FirebaseFirestore;", "g", "()Lcom/google/firebase/firestore/FirebaseFirestore;", "b", "Lcom/google/firebase/firestore/remote/x;", "getSerializer$com_google_firebase_firebase_firestore", "()Lcom/google/firebase/firestore/remote/x;", "Lcom/google/firebase/firestore/f0;", "getUserDataReader$com_google_firebase_firebase_firestore", "()Lcom/google/firebase/firestore/f0;", "d", "Ljava/util/List;", "k", "()Ljava/util/List;", "Ll30/m;", "j", "rewrittenStages", "Lnv/h$a;", "h", "()Lnv/h$a;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FirebaseFirestore firestore;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final com.google.firebase.firestore.remote.x serializer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f0 userDataReader;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<rv.r<?>> stages;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l30.m rewrittenStages;

    /* JADX WARN: Multi-variable type inference failed */
    public a0(FirebaseFirestore firebaseFirestore, com.google.firebase.firestore.remote.x serializer, f0 userDataReader, List<? extends rv.r<?>> stages, h.a aVar) {
        kotlin.jvm.internal.s.i(serializer, "serializer");
        kotlin.jvm.internal.s.i(userDataReader, "userDataReader");
        kotlin.jvm.internal.s.i(stages, "stages");
        this.firestore = firebaseFirestore;
        this.serializer = serializer;
        this.userDataReader = userDataReader;
        this.stages = stages;
        this.rewrittenStages = l30.n.b(new z30.a() { // from class: com.google.firebase.firestore.y
            @Override // z30.a
            public final Object invoke() {
                return a0.l(this.f19605a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence d(rv.r stage) {
        kotlin.jvm.internal.s.i(stage, "stage");
        return stage.b();
    }

    private final C2955r f() {
        return new C2955r(this);
    }

    private final rv.q i() {
        for (rv.r rVar : kotlin.collections.u.T(j())) {
            if (rVar instanceof rv.q) {
                return (rv.q) rVar;
            }
        }
        throw vv.b.a("RealtimePipeline must contain at least one Sort stage (ensured by RewriteStages).", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List l(a0 a0Var) {
        List listC = kotlin.collections.u.c();
        boolean z11 = false;
        for (rv.r<?> rVar : a0Var.stages) {
            if (rVar instanceof rv.l) {
                if (!z11) {
                    listC.add(rv.q.INSTANCE.a());
                    z11 = true;
                }
                listC.add(rVar);
            } else if (rVar instanceof rv.q) {
                listC.add(((rv.q) rVar).l());
                z11 = true;
            } else {
                listC.add(rVar);
            }
        }
        if (!z11) {
            listC.add(rv.q.INSTANCE.a());
        }
        return kotlin.collections.u.a(listC);
    }

    public final String c() {
        return kotlin.collections.u.C0(j(), "|", null, null, 0, null, new z30.l() { // from class: com.google.firebase.firestore.z
            @Override // z30.l
            public final Object invoke(Object obj) {
                return a0.d((rv.r) obj);
            }
        }, 30, null);
    }

    public final Comparator<pv.h> e() {
        return i().k(f());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) other;
        if (kotlin.jvm.internal.s.e(this.serializer.a(), a0Var.serializer.a())) {
            return kotlin.jvm.internal.s.e(j(), a0Var.j());
        }
        return false;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final FirebaseFirestore getFirestore() {
        return this.firestore;
    }

    public final h.a h() {
        return null;
    }

    public int hashCode() {
        return (this.serializer.a().hashCode() * 31) + this.stages.hashCode();
    }

    public final List<rv.r<?>> j() {
        return (List) this.rewrittenStages.getValue();
    }

    public final List<rv.r<?>> k() {
        return this.stages;
    }

    public final cx.t m() {
        t.b bVarD0 = cx.t.d0();
        r.b bVarF0 = cx.r.f0();
        List<rv.r<?>> listJ = j();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listJ, 10));
        Iterator<T> it = listJ.iterator();
        while (it.hasNext()) {
            arrayList.add(((rv.r) it.next()).e(this.userDataReader));
        }
        bVarD0.B(bVarF0.B(arrayList).build());
        cx.t tVarBuild = bVarD0.build();
        kotlin.jvm.internal.s.h(tVarBuild, "build(...)");
        return tVarBuild;
    }

    public String toString() {
        return c();
    }
}
