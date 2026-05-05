package p40;

import java.util.Collection;

/* JADX INFO: compiled from: CallableMemberDescriptor.java */
/* JADX INFO: loaded from: classes5.dex */
public interface b extends p40.a, d0 {

    /* JADX INFO: compiled from: CallableMemberDescriptor.java */
    public enum a {
        DECLARATION,
        FAKE_OVERRIDE,
        DELEGATION,
        SYNTHESIZED;

        public boolean a() {
            return this != FAKE_OVERRIDE;
        }
    }

    void C0(Collection<? extends b> collection);

    b Q(m mVar, e0 e0Var, u uVar, a aVar, boolean z11);

    @Override // p40.a, p40.m
    b a();

    @Override // p40.a
    Collection<? extends b> d();

    a getKind();
}
