package dev.bajiepka.graphql_payments.entity.base;

import dev.bajiepka.graphql_payments.entity.ClientEntity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public class AuditedBaseEntity extends BaseEntity {

    @OneToOne
    @JoinColumn(name = "created_by", referencedColumnName = "id")
    public ClientEntity createdBy;
}
