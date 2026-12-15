package be.splynter.craftcode.invoice.invoice;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {

	List<Invoice> findByOrgIdAndCreatedByOrderByNumber(String orgId, String createdBy);

	Optional<Invoice> findByIdAndOrgIdAndCreatedBy(Long id, String orgId, String createdBy);

	Optional<Invoice> findByNumber(String number);
}
