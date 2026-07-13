package digital_wallet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import digital_wallet.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

}
