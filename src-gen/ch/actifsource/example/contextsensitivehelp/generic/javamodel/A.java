package ch.actifsource.example.contextsensitivehelp.generic.javamodel;

import ch.actifsource.util.collection.IMultiMapOrdered;
import ch.actifsource.core.dynamic.*;

@edu.umd.cs.findbugs.annotations.SuppressWarnings("EQ_DOESNT_OVERRIDE_EQUALS")
public class A extends DynamicResource implements IA {

  public static final ch.actifsource.core.dynamic.IDynamicResource.IFactory<IA> FACTORY = new ch.actifsource.core.dynamic.IDynamicResource.IFactory<IA>() {
    
    @Override
    public IA create() {
      return new A();
    }
    
    @Override
    public IA create(IDynamicResourceRepository resourceRepository, ch.actifsource.core.Resource resource) {
      return new A(resourceRepository, resource);
    }
  
  };

  public A() {
    super(IA.TYPE_ID);
  }
  
  public A(ch.actifsource.core.Resource resource) {
    super(resource, IA.TYPE_ID);
  }
  
  public A(IDynamicResourceRepository resourceRepository, ch.actifsource.core.Resource resource) {
    super(resourceRepository, resource, IA.TYPE_ID);
  }

  // attributes
  
  @Override
  public java.lang.String selectName() {
    return _getSingleAttribute(java.lang.String.class, ch.actifsource.core.CorePackage.NamedResource_name);
  }
    
  public void setName(java.lang.String name) {
     _setSingleAttribute(ch.actifsource.core.CorePackage.NamedResource_name, name);
  }

  // relations
  
  @Override
  public ch.actifsource.core.javamodel.IClass selectTypeOf() {
    return _getSingle(ch.actifsource.core.javamodel.IClass.class, ch.actifsource.core.CorePackage.Resource_typeOf);
  }

  public A setTypeOf(ch.actifsource.core.javamodel.IClass typeOf) {
    _setSingle(ch.actifsource.core.CorePackage.Resource_typeOf, typeOf);
    return this;
  }
    
  // accept property value visitor
  @Override
  public void accept(IPropertyValueVisitor visitor) {
    // attributes
    _acceptSingleAttribute(java.lang.String.class, ch.actifsource.core.CorePackage.NamedResource_name, visitor);
    // relations
    _acceptSingle(ch.actifsource.core.javamodel.IClass.class, ch.actifsource.core.CorePackage.Resource_typeOf, visitor);
  }

}
/* Actifsource ID=[4d723cb5-db37-11de-82b8-17be2e034a3b,17fe6a3c-945d-11ea-b3a6-d17cd8d6e816,ps7qZSXR4WaAOBSFPrHr4I67qkY=] */
