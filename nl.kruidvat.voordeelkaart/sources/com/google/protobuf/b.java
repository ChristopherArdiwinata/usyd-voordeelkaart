package com.google.protobuf;

import com.google.protobuf.u0;

/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<MessageType extends u0> implements e1<MessageType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p f20286a = p.b();

    private MessageType d(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw e(messagetype).a().k(messagetype);
    }

    private UninitializedMessageException e(MessageType messagetype) {
        return messagetype instanceof a ? ((a) messagetype).l() : new UninitializedMessageException(messagetype);
    }

    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public MessageType a(i iVar, p pVar) throws InvalidProtocolBufferException {
        return (MessageType) d(h(iVar, pVar));
    }

    @Override // com.google.protobuf.e1
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public MessageType b(j jVar, p pVar) throws InvalidProtocolBufferException {
        return (MessageType) d(c(jVar, pVar));
    }

    public MessageType h(i iVar, p pVar) throws InvalidProtocolBufferException {
        j jVarY = iVar.y();
        MessageType messagetypeC = c(jVarY, pVar);
        try {
            jVarY.a(0);
            return messagetypeC;
        } catch (InvalidProtocolBufferException e11) {
            throw e11.k(messagetypeC);
        }
    }
}
