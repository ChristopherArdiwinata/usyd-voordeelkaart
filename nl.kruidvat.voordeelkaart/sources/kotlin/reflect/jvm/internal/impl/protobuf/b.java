package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.o;

/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b<MessageType extends o> implements q<MessageType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f45150a = f.c();

    private MessageType e(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw f(messagetype).a().i(messagetype);
    }

    private UninitializedMessageException f(MessageType messagetype) {
        return messagetype instanceof a ? ((a) messagetype).b() : new UninitializedMessageException(messagetype);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public MessageType d(InputStream inputStream, f fVar) throws InvalidProtocolBufferException {
        return (MessageType) e(j(inputStream, fVar));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public MessageType a(InputStream inputStream, f fVar) throws InvalidProtocolBufferException {
        return (MessageType) e(k(inputStream, fVar));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public MessageType b(d dVar, f fVar) throws InvalidProtocolBufferException {
        return (MessageType) e(l(dVar, fVar));
    }

    public MessageType j(InputStream inputStream, f fVar) throws InvalidProtocolBufferException {
        try {
            int i11 = inputStream.read();
            if (i11 == -1) {
                return null;
            }
            return (MessageType) k(new a.AbstractC0646a.C0647a(inputStream, e.B(i11, inputStream)), fVar);
        } catch (IOException e11) {
            throw new InvalidProtocolBufferException(e11.getMessage());
        }
    }

    public MessageType k(InputStream inputStream, f fVar) throws InvalidProtocolBufferException {
        e eVarG = e.g(inputStream);
        MessageType messagetypeC = c(eVarG, fVar);
        try {
            eVarG.a(0);
            return messagetypeC;
        } catch (InvalidProtocolBufferException e11) {
            throw e11.i(messagetypeC);
        }
    }

    public MessageType l(d dVar, f fVar) throws InvalidProtocolBufferException {
        e eVarO = dVar.o();
        MessageType messagetypeC = c(eVarO, fVar);
        try {
            eVarO.a(0);
            return messagetypeC;
        } catch (InvalidProtocolBufferException e11) {
            throw e11.i(messagetypeC);
        }
    }
}
