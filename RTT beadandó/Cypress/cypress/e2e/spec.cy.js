describe('template spec', () => {
  it('passes', () => {

    // .\node_modules\.bin\cypress open

    cy.visit('https://www.saucedemo.com/')

    // rossz login
    cy.get('input[id="user-name"]').type('blablabla')
    cy.get('input[id="password"]').type('blablabla')
    cy.get('input[id="login-button"]').click()

    // error
    cy.get('div[class="error-message-container error"]').should('exist')
    cy.get('button[class="error-button"]').click()

    // nincs error
    cy.get('div[class="error-message-container error"]').should('not.exist')

    // jó login
    cy.get('input[id="user-name"]').clear().type('standard_user')
    cy.get('input[id="password"]').clear().type('secret_sauce')
    cy.get('input[id="login-button"]').click()

    // oldal beenged
    cy.contains('Products').should('exist')

    // termék kosárba rakása és kivétele
    cy.get('button[id="add-to-cart-sauce-labs-backpack"]').click()
    cy.get('div[id="shopping_cart_container"]').click()
    cy.contains('Your Cart').should('exist')
    cy.contains('Sauce Labs Backpack').should('exist')
    cy.get('button[id="remove-sauce-labs-backpack"]').click()
    cy.contains('Sauce Labs Backpack').should('not.exist')
    
    // vissza
    cy.get('button[id="react-burger-menu-btn"]').click()
    cy.get('a[id="inventory_sidebar_link"]').click()
    cy.contains('Products').should('exist')

    // termék kosárba, checkout kezdése
    cy.get('button[id="add-to-cart-sauce-labs-backpack"]').click()
    cy.get('div[id="shopping_cart_container"]').click()
    cy.contains('Your Cart').should('exist')
    cy.contains('Sauce Labs Backpack').should('exist')
    cy.get('button[id="checkout"]').click()

    // adatok beírása
    cy.contains('Checkout: Your Information').should('exist')
    cy.get('input[id="first-name"]').type('John')
    cy.get('input[id="last-name"]').type('Doe')
    cy.get('input[id="postal-code"]').type('1234')
    cy.get('input[id="continue"]').click()

    // rendelés sikere
    cy.get('button[id="finish"]').click()
    cy.contains('Thank you for your order!').should('exist')
  })
})