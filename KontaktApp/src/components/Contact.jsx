import React from 'react'
import { Link } from 'react-router-dom'

const Contact = ({ contact, onDeleteContact }) => {
  return (
    <div className="contact__item">
        <Link to={`/contacts/${contact.id}`} style={{ display: 'block', width: '100%', textDecoration: 'none' }}>
            <div className="contact__header">
                <div className="contact__image">
                    <img src={contact.photoUrl || 'https://via.placeholder.com/100'} alt={contact.name}  />
                </div>
                <div className="contact__details">
                    <p className="contact_name">{contact.name.substring(0, 15)} </p>
                    <p className="contact_title">{contact.title}</p>
                </div>
            </div>
            <div className="contact__body">
                <p><i className="bi bi-envelope"></i> {contact.email.substring(0, 20)} </p>
                <p><i className="bi bi-geo"></i> {contact.address}</p>
                <p><i className="bi bi-telephone"></i> {contact.phone}</p>
                <p>{contact.status === 'Active' ? <i className='bi bi-check-circle'></i> : 
                    <i className='bi bi-x-circle'></i>} {contact.status}</p>
            </div>
        </Link>

        <div style={{ marginTop: '10px', display: 'flex', justifyContent: 'flex-end' }}>
            <button 
                onClick={(e) => {
                    e.preventDefault();
                    e.stopPropagation();
                    onDeleteContact(contact.id);
                }} 
                className="btn btn-danger"
                style={{ fontSize: '0.8rem' }}
            >
                <i className="bi bi-trash"></i> Delete
            </button>
        </div>
    </div>
  )
}

export default Contact