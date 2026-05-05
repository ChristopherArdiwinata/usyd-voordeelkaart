package z40;

import g40.j;
import g40.l;
import java.lang.Enum;
import java.util.List;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import q50.b;

/* JADX INFO: compiled from: FlagDelegatesImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b<Node, E extends Enum<E>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j<Node, Integer> f91923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.d<? extends i.a> f91924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r30.a<E> f91925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<d> f91926d;

    public b(j<Node, Integer> flags, b.d<? extends i.a> protoSet, r30.a<E> entries, List<d> flagValues) {
        s.i(flags, "flags");
        s.i(protoSet, "protoSet");
        s.i(entries, "entries");
        s.i(flagValues, "flagValues");
        this.f91923a = flags;
        this.f91924b = protoSet;
        this.f91925c = entries;
        this.f91926d = flagValues;
    }

    public final E a(Node node, l<?> property) {
        s.i(property, "property");
        return this.f91925c.get(this.f91924b.d(this.f91923a.get(node).intValue()).getNumber());
    }
}
