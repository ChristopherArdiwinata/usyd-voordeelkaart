package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.p0;

/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<MessageType extends p0> implements x0<MessageType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o f18715a = o.b();

    private MessageType c(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw d(messagetype).a().k(messagetype);
    }

    private UninitializedMessageException d(MessageType messagetype) {
        return messagetype instanceof a ? ((a) messagetype).e() : new UninitializedMessageException(messagetype);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.x0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public MessageType b(h hVar, o oVar) throws InvalidProtocolBufferException {
        return (MessageType) c(f(hVar, oVar));
    }

    public MessageType f(h hVar, o oVar) throws InvalidProtocolBufferException {
        i iVarO = hVar.o();
        MessageType messagetypeA = a(iVarO, oVar);
        try {
            iVarO.a(0);
            return messagetypeA;
        } catch (InvalidProtocolBufferException e11) {
            throw e11.k(messagetypeA);
        }
    }
}
